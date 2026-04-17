import java.util.ArrayList;
import java.util.List;
import java.util.Random;

abstract class Match
{
    int ScoreTeam1 = 0;
    int ScoreTeam2 = 0;

    public Match(int ScoreTeam1, int ScoreTeam2)
    {
        this.ScoreTeam1 = ScoreTeam1;
        this.ScoreTeam2 = ScoreTeam2;
    }
    int GetWinnerTeam() // Хоть эта функция будет перезаписана, ее не нужно никак обозначать
    {
        if (ScoreTeam1 > ScoreTeam2) return 1;
        else if (ScoreTeam2 > ScoreTeam1) return 2;
        else return 0;
    }
    abstract String GetType();
}
class UsualMatch extends Match // implements(interface)/extends(class) = :
{
    public UsualMatch(int ScoreTeam1, int ScoreTeam2){ super(ScoreTeam1, ScoreTeam2); }
    @Override
    String GetType() { return "Обычний матч"; } 
}
class Thournir extends Match
{
    public Thournir(int ScoreTeam1, int ScoreTeam2){ super(ScoreTeam1, ScoreTeam2); }
    @Override
    int GetWinnerTeam() {
        if (ScoreTeam1 > ScoreTeam2) return 1;
        else if (ScoreTeam2 > ScoreTeam1) return 2;
        else
        {
            return new Random().nextInt(2) + 1;
        }
    }
    @Override
    String GetType() { return "Турнир"; }
}
public class Program
{
    public static void main(String[] args)
    {
        List<Match> matches = new ArrayList<>();
        matches.add(new UsualMatch(0, 0));
        matches.add(new UsualMatch(1, 2));
        matches.add(new UsualMatch(2, 1));
        matches.add(new Thournir(0, 0));
        matches.add(new Thournir(1, 2));
        matches.add(new Thournir(2, 1));

        for(var i : matches)
        {
            System.out.println("Тип матча: " + i.GetType());
            System.out.println("1 команда: " + i.ScoreTeam1 + "; 2 команда: " + i.ScoreTeam2);
            System.out.println("Победила комманда: " + i.GetWinnerTeam());
            System.out.println();
        }
    }
}