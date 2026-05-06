import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
/*        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("i = " + i);
        
        }*/
        String s="MCMXCIV";
        System.out.println(romanToInt(s));
    }

    public static int romanToInt(String s) {
        int total=0;
        int temp=0;
        for(int i=0;i<s.length();i++){
            temp=i;
            switch(s.charAt(i)){
                case 'I':
                    total+=1;
                    break;
                case 'V':
                    if(temp != 0){
                        if(s.charAt(temp-1) == 'I'){
                            total-=1;
                            total+=4;
                            //if( temp!= s.length()-1) i++;
                            break;
                        }else{
                            total+=5;
                            break;
                        }
                    }else{
                        total+=5;
                        break;
                    }

                case 'X':
                    if(temp != 0){
                        if(s.charAt(temp-1) == 'I'){
                            total-=1;
                            total+=9;
                            //if( temp!= s.length()-1) i++;
                            break;
                        }else{
                            total+=10;
                            break;
                        }
                    }else{
                        total+=10;
                        break;
                    }
                case 'L':
                    if(temp != 0){
                        if(s.charAt(temp-1) == 'X'){
                            total-=10;
                            total+=40;
                            //if( temp!= s.length()-1) i++;
                            break;
                        }else{
                            total+=50;
                            break;
                        }
                    }else{
                        total+=50;
                        break;
                    }
                case 'C':
                    if(temp != 0){
                        if(s.charAt(temp-1) == 'X'){
                            total-=10;
                            total+=90;
                            //if( temp!= s.length()-1) i++;
                            break;
                        }else{
                            total+=100;
                            break;
                        }
                    }else{
                        total+=100;
                        break;
                    }
                case 'D':
                    if(temp != 0){
                        if(s.charAt(temp-1) == 'C'){
                            total-=100;
                            total+=400;
                            //if( temp!= s.length()-1) i++;
                            break;
                        }else{
                            total+=500;
                            break;
                        }
                    }else{
                        total+=500;
                        break;
                    }
                case 'M':
                    if(temp != 0){
                        if(s.charAt(temp-1) == 'C'){
                            total-=100;
                            total+=900;
                            //if( temp!= s.length()-1) i++;
                            break;
                        }else{
                            total+=1000;
                            break;
                        }
                    }else{
                        total+=1000;
                        break;
                    }
            }
        }
        return total;
    }
}