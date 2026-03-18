import java.util.ArrayList;
import java.util.List;

public class UserRepository{
    private List<User> listarTudo = new ArrayList <>();

    public void salvar (User user){
        listarTudo.add(user);
    }

    public List<User> listarTudo(){
        return listarTudo;
    }
}