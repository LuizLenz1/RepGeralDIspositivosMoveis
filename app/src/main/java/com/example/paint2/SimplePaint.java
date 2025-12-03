package com.example.paint2;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

public class SimplePaint extends View {

    List<Paint> mPaintList;
    List<Path> mPathList;
    Paint currentPaint;
    Path currentPath;
    ColorDrawable currentColor;
    int shapeType = 0; // 0 = Livre, 1 = Quadrado, 2 = Circulo
    float startX, startY; // Para guardar onde o clique começou

    public SimplePaint(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        mPaintList = new ArrayList<Paint>();
        mPathList = new ArrayList<Path>();
        currentColor = new ColorDrawable();
        currentColor.setColor(Color.BLACK);
        initLayerDrawn();
    }

    private void initLayerDrawn() {
        currentPath = new Path();
        currentPaint = new Paint();
        currentPaint.setStyle(Paint.Style.STROKE);
        currentPaint.setStrokeWidth(20f);
        currentPaint.setColor(currentColor.getColor());

    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);

        for (int i = 0; i < mPathList.size(); i++) {
            canvas.drawPath(mPathList.get(i), mPaintList.get(i));
        }

        // Desenha o traço que está sendo feito agr
        if (currentPath != null) {
            canvas.drawPath(currentPath, currentPaint);
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        float x = event.getX();
        float y = event.getY();

        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                startX = x;
                startY = y;

                currentPath = new Path();
                currentPath.moveTo(x, y);

                mPathList.add(currentPath);
                mPaintList.add(new Paint(currentPaint));
                break;

            case MotionEvent.ACTION_MOVE:
                if (shapeType == 0) {
                    currentPath.lineTo(x, y);
                } else {

                    currentPath.reset();

                    float left = Math.min(startX, x);
                    float top = Math.min(startY, y);
                    float right = Math.max(startX, x);
                    float bottom = Math.max(startY, y);

                    if (shapeType == 1) {
                        currentPath.addRect(left, top, right, bottom, Path.Direction.CW);
                    } else if (shapeType == 2) {

                        float radius = (float) Math.hypot(x - startX, y - startY) / 2;
                        float centerX = (startX + x) / 2;
                        float centerY = (startY + y) / 2;
                        currentPath.addCircle(centerX, centerY, radius, Path.Direction.CW);
                    }
                }
                break;

            case MotionEvent.ACTION_UP:

                break;
        }

        invalidate();
        return true;
    }

    public void setNewColor(int color) {
        currentColor.setColor(color);
        currentPaint.setColor(color);
    }
    public void setShapeType(int type) {
        this.shapeType = type;
    }
    public void setStrokeWidth(int width) {
        currentPaint.setStrokeWidth(width);
    }
    public void setClear() {
        mPathList.clear();   // Apaga os caminhos
        mPaintList.clear();  // Apaga as tintas salvas
        currentPath = null;  // Reseta o traço atual
        invalidate();        // Redesenha a tela (agora vazia)
    }


}
