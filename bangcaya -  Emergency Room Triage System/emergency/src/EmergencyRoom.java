import java.util.*;

//Kerk Janssen Bangcaya

class Patient implements Comparable<Patient> {
  private String name;
  private int priority;
  private String condition;
  private String arrivalTime;

  public Patient(String name, int priority, String condition, String arrivalTime) {
    this.name = name;
    this.priority = priority;
    this.condition = condition;
    this.arrivalTime = arrivalTime;

  }

  public int getPriority() { return priority; }
  public String getName() { return name; }
  public String getCondition() { return condition; }
  public String getArrivalTime() { return arrivalTime; }
  @Override

  public int compareTo(Patient other) {
    if (this.priority != other.priority) {
      return Integer.compare(this.priority, other.priority);

    }
    return this.arrivalTime.compareTo(other.arrivalTime);
  }

  @Override
  public String toString() {
    return "[P" + priority + "] " + name + " - " + condition + " (" + arrivalTime + ")";

  }
}

class ERQueue {
  private PriorityQueue<Patient> queue;

  public ERQueue() {
    queue = new PriorityQueue<>();
  }


  public void arrive(String name, int priority, String condition, String time) {
    queue.add(new Patient(name, priority, condition, time));
  }

  public void treatNext() {
    if (queue.isEmpty()) {
      System.out.println(">>> No patients to treat.");
      return;
    }
    Patient next = queue.poll();
    System.out.println("\n>>> Treating patient now...");
    System.out.println("Treated: " + next);

  }
  public void displayQueue() {
    System.out.println("\n=== UPDATED QUEUE ===");
    System.out.println("Patients Waiting: " + queue.size());
    int i = 1;
    List<Patient> list = new ArrayList<>(queue);
    Collections.sort(list);
    for (Patient p : list) {
      System.out.println(i + ". " + p);
      i++;

    }
  }
}


public class EmergencyRoom {
  public static void main(String[] args) {
    ERQueue er = new ERQueue();
    Scanner sc = new Scanner(System.in);


    while (true) {
      System.out.println("\n--- EMERGENCY ROOM MENU ---");
      System.out.println("1. Add Patient");
      System.out.println("2. Treat Next Patient");
      System.out.println("3. Display Queue");
      System.out.println("4. Exit");
      System.out.print("Enter choice: ");
      int choice = sc.nextInt();
      sc.nextLine();

      switch (choice) {
        case 1:
          System.out.print("Enter patient name: ");
          String name = sc.nextLine();
          System.out.print("Enter priority (1=Critical, 2=Serious, 3=Stable, 4=Minor): ");
          int priority = sc.nextInt();
          sc.nextLine();
          System.out.print("Enter condition: ");
          String condition = sc.nextLine();
          System.out.print("Enter arrival time (HH:MM): ");
          String time = sc.nextLine();
          er.arrive(name, priority, condition, time);
          break;
        case 2:

          er.treatNext();
          break;
        case 3:
          er.displayQueue();
          break;
        case 4:
          System.out.println("Exiting system...");
          sc.close();
          return;
        default:
          System.out.println("Invalid choice. Try again.");
      }
    }
  }
}

