public class User {
    public int id;
    public String nameUser;
    public String nameGame;

    public User (){

    }

    public User (int id, String nameUser, String nameGame){
        this.id = id;
        this.nameUser = nameUser;
        this.nameGame = nameGame;
    }

    public int getId (){
        return id;
    }

    public String getNameUser(){
        return nameUser;
    }

    public String getNameGame(){
        return nameGame;
    }
}