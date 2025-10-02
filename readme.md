1) O gerenciamento do ciclo de vida de uma Activity impacta diretamente na performance e no uso de memória. A forma como a gente implementa os recursos de ciclo de vida define como o app se comporta, se você por exemplo continua executando tarefa de rede ou atualizações de localização enquanto está em segundo plano (onStop), ele suga a bateria. Em um app com várias telas, isso vai escalando cada vez mais e essas falhas de otimização se acumulam. Já o
   onSaveInstanceState() pode ser usados para garantir que dados cruciais não sejam perdidos, já q ele é chamado pelo sistema antes que a activity seja cortada, permitindo salvar dados e onRestoreInstance é bem parecido.




2)  manifest é o coração do aplicativo, este arquivo descreve informações essenciais para o sistema Android e ferramentas de compilação. Ele é resoponsavel por declarar vários componentes do app, permissões e etc.

•res: Pasta que contém todos os recursos não relacionados ao código do aplicativo. Separar esses recursos do código permite que o Android selecione os mais apropriados para diferentes configurações de dispositivo (como idioma ou tamanho de tela).

•R:  É uma classe gerada automaticamente pelo Android. Ela funciona como uma ponte entre o código e os recursos da pasta res.

•Activitys: São basicamente o conjunto das classes do Java. Cada Activity tem layout que define sua interface visual. 