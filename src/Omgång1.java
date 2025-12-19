import java.util.Arrays;
import java.util.Scanner;

public class Omgång1 {


    // 2d array- visa bräde med frågor i början

    public String[][] Board_Intro={

            {"|Welcome to round 1? |"},
            {"|------------------|"},
            {"|Here it begins your journey!|"},
            {"|---------------------|"},
            {"|Be patience!|"}
    };







    public void first_round_question1(){

        String[][] Questions_intro1={

                {"|1.Who won world cup 2002?|"},
                {"|--------------------------|"},
                {"|Who won euro 1998?|"},
                {"|---------------------------|"},
                {"|Who won world cup 1990?|"},
                {"|--------------------------------------|"}

        };

        for(int i=0;i<Questions_intro1.length;i++){

            for(int j=0;j<Questions_intro1[i].length;j++){
                System.out.println(Questions_intro1[i][j]+" ");
            }
        }
    }


    public void first_round_question2(){





    }






//    public boolean Check_anwer_first1(String answer)


}
