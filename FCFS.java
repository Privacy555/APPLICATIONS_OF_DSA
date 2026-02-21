
import java.util.*;
class FCFS{
    public static void main(String args[]){
        ArrayList<Integer>AT=new ArrayList<>();
        ArrayList<Integer>BT=new ArrayList<>();
        AT.add(0);
        AT.add(1);
        AT.add(1);
        AT.add(6);

        BT.add(2);
        BT.add(2);
        BT.add(3);
        BT.add(4);
        int n=AT.size();

        Queue<Integer>ready=new LinkedList<>();
        int processCount=0,time=0,nextArrival=0;
        while(processCount<n){

            //to add all the process in ready queue that arrive in this time
            while(nextArrival < n && AT.get(nextArrival) <= time){
                ready.offer(nextArrival);
                System.out.println("Process-> "+(nextArrival)+" entered in ready queue in unit time "+time+"\n");
                nextArrival++;
            }

            //execution 
            if(!ready.isEmpty()){
                int bt=0;
                int current=ready.poll();
                System.out.println("Process-> "+(current)+" started executing.");
                while(bt<BT.get(current)){
                    System.out.println("Process----------> "+(current)+" executed for unit time "+time);

                    //to store all the process in ready queue that arrive in this time
                    while(nextArrival<=n-1 && time==AT.get(nextArrival)){
                        System.out.println("\n"+"Process-> "+(nextArrival)+" entered in ready queue in unit time "+time+"\n");
                        ready.offer(nextArrival);
                        nextArrival++;
                    }

                    time++;
                    bt++;
                }

                System.out.println("=====Process-> "+(current)+" completed its execution at the end of time "+(time-1)+" =====\n\n");
                processCount++;
            }else{
                System.out.println("\n + + + + + + + + + CPU is in ideal state for unit time "+time +"\n \n");
                time++;
            }
        }
    }
}