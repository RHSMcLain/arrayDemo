import java.util.ArrayList;

public class Club {
    String clubName = "My Club";
    ArrayList<String> members = new ArrayList<String>();

    public void addMember(String newName){
        members.add(newName);

    }
    public void listMembers(){
        int i = 0;
        System.out.println("The members of club " + clubName);
        System.out.println("-------------------------------");
        while (i < members.size()){
            System.out.println(members.get(i));
            i++;
        }
    }
}

