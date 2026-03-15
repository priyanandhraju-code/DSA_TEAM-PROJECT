package auth;

import java.util.HashMap;

public class AuthenticationService {

    private HashMap<String,String> users = new HashMap<>();
    private HashMap<String,String> sessions = new HashMap<>();

    public void register(String id,String password){
        users.put(id,password);
    }

    public boolean login(String id,String password){

        if(users.containsKey(id) && users.get(id).equals(password)){
            sessions.put(id,"ACTIVE_SESSION");
            return true;
        }

        return false;
    }

    public void showSessions(){
        System.out.println("Active Sessions: " + sessions);
    }
}