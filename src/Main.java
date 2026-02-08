
import repository.AssuranceRepositoryNosql;
import repository.IAssuranceRepository;
import repository.implement.AssuranceRepository;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        IAssuranceRepository assuranceRepository=new AssuranceRepositoryNosql();
       // assuranceRepository.insert(new Assurance("Rene Ignace",100000));
       // assuranceRepository.insert(new Assurance("WADJA Christian",100000));
       // assuranceRepository.insert(new Assurance("Patrick",150000));
     //   assuranceRepository.insert(new Assurance("BAGAMBOULA",190000));
        //assuranceRepository.delete(4);
      assuranceRepository.findAll().forEach(System.out::println);
        //Assurance assurance=assuranceRepository.findById(2);
       // assurance.setNomClient("Christian");
        //assurance.setMontant(500000);
        //assuranceRepository.update(assurance);

       // System.out.println(assuranceRepository.findById(2));
       /*
      GestionAssurance gestionAssurance=new GestionAssurance();
      AssuranceAuto assuranceAuto=new AssuranceAuto("WADJA Christian",200000,"AK123DK",5,10);
      AssuranceAuto assuranceAuto2=new AssuranceAuto("RENE Ignace",100000,"AK143DK",10,10);
      AssuranceHabitat assuranceHabitat=new AssuranceHabitat("Ndeye Diop",300000,"DAKAR",true,500);
      AssuranceHabitat assuranceHabitat2=new AssuranceHabitat("Awa Fatoumata",250000,"THIES",false,200);

      Assurance[] assurances=new Assurance[Assurance.getCompteur()];
      assurances[0]=assuranceAuto;
      assurances[1]=assuranceAuto2;
      assurances[2]=assuranceHabitat;
      assurances[3]=assuranceHabitat2;
     gestionAssurance.afficherInfos(assurances, AssuranceEnum.Auto.label);
       */

    }
}

