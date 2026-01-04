package com.mineops.main;

import java.time.LocalDate;
import java.util.Scanner;

import com.mineops.dao.*;
import com.mineops.entity.*;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MineSiteDAO msDao = new MineSiteDAO();
        EquipmentDAO eqDao = new EquipmentDAO();
        WorkerDAO wDao = new WorkerDAO();
        ShiftLogDAO shDao = new ShiftLogDAO();
        ProductionLogDAO pDao = new ProductionLogDAO();
        EquipmentUsageDAO uDao = new EquipmentUsageDAO();
        SafetyIncidentDAO siDao = new SafetyIncidentDAO();

        while (true) {
            System.out.println("\n=== MineOps Lite ===");
            System.out.println("1. Register Mine Site");
            System.out.println("2. Update Mine Status");
            System.out.println("3. Register Equipment");
            System.out.println("4. Transfer Equipment");
            System.out.println("5. Register Worker");
            System.out.println("6. Create Shift");
            System.out.println("7. Record Production");
            System.out.println("8. Record Equipment Usage");
            System.out.println("9. Log Safety Incident");
            System.out.println("10. Close Safety Incident");
            System.out.println("11. Exit");

            System.out.print("Choice: ");
            int ch = sc.nextInt();

            switch (ch) {

                case 1: // Register Mine
                    System.out.print("Mine ID: ");
                    int mid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: ");
                    String mname = sc.nextLine();
                    System.out.print("Location: ");
                    String loc = sc.nextLine();
                    System.out.print("Status: ");
                    String ms = sc.nextLine();

                    if (!msDao.exists(mid)) {
                        MineSite m = new MineSite();
                        m.setMineId(mid);
                        m.setName(mname);
                        m.setLocation(loc);
                        m.setStatus(ms);
                        msDao.save(m);
                        System.out.println("Mine registered.");
                    } else System.out.println("Mine exists!");
                    break;

                case 2: // Update Mine
                    System.out.print("Mine ID: "); int um = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New Status: "); String ns = sc.nextLine();
                    msDao.updateStatus(um, ns);
                    System.out.println("Status updated.");
                    break;

                case 3: // Equipment
                    Equipment e = new Equipment();
                    System.out.print("Equipment ID: "); e.setEquipmentId(sc.nextInt());
                    System.out.print("Mine ID: "); e.setMineId(sc.nextInt());
                    sc.nextLine();
                    System.out.print("Name: "); e.setName(sc.nextLine());
                    System.out.print("Type: "); e.setType(sc.nextLine());
                    System.out.print("Status: "); e.setStatus(sc.nextLine());
                    System.out.print("Purchase Date (YYYY-MM-DD): ");
                    e.setPurchaseDate(LocalDate.parse(sc.nextLine()));
                    eqDao.save(e);
                    System.out.println("Equip saved.");
                    break;

                case 4: // Transfer
                    System.out.print("Equipment ID: "); int tid = sc.nextInt();
                    System.out.print("New Mine ID: "); int nm = sc.nextInt();
                    eqDao.transfer(tid, nm);
                    System.out.println("Transferred.");
                    break;

                case 5: // Worker
                    Worker w = new Worker();
                    System.out.print("Worker ID: "); w.setWorkerId(sc.nextInt());
                    System.out.print("Mine ID: "); w.setMineId(sc.nextInt());
                    sc.nextLine();
                    System.out.print("Name: "); w.setName(sc.nextLine());
                    System.out.print("Role: "); w.setRole(sc.nextLine());
                    System.out.print("Phone: "); w.setPhone(sc.nextLine());
                    wDao.save(w);
                    System.out.println("Worker added.");
                    break;

                case 6: // Shift
                    ShiftLog sl = new ShiftLog();
                    System.out.print("Shift ID: "); sl.setShiftId(sc.nextInt());
                    System.out.print("Mine ID: "); sl.setMineId(sc.nextInt());
                    System.out.print("Date (YYYY-MM-DD): "); sl.setShiftDate(LocalDate.parse(sc.next()));
                    System.out.print("Type: "); sl.setShiftType(sc.next());
                    System.out.print("Supervisor ID: "); sl.setSupervisorId(sc.nextInt());
                    shDao.save(sl);
                    System.out.println("Shift logged.");
                    break;

                case 7: // Production
                    ProductionLog pl = new ProductionLog();
                    System.out.print("Prod ID: "); pl.setProdId(sc.nextInt());
                    System.out.print("Mine ID: "); pl.setMineId(sc.nextInt());
                    System.out.print("Shift ID (0 if none): "); int sid = sc.nextInt();
                    if (sid != 0) pl.setShiftId(sid);
                    System.out.print("Date: "); pl.setLogDate(LocalDate.parse(sc.next()));
                    System.out.print("Tonnes: "); pl.setTonnes(sc.nextDouble());
                    System.out.print("Grade: "); pl.setGrade(sc.nextDouble());
                    pDao.save(pl);
                    System.out.println("Production recorded.");
                    break;

                case 8: // Equipment usage
                    EquipmentUsage eu = new EquipmentUsage();
                    System.out.print("Usage ID: "); eu.setUsageId(sc.nextInt());
                    System.out.print("Mine ID: "); eu.setMineId(sc.nextInt());
                    System.out.print("Equip ID: "); eu.setEquipmentId(sc.nextInt());
                    System.out.print("Date: "); eu.setUsageDate(LocalDate.parse(sc.next()));
                    System.out.print("Running hrs: "); eu.setRunningHours(sc.nextDouble());
                    System.out.print("Breakdown (Y/N): "); eu.setBreakdown(sc.next());
                    System.out.print("Downtime: "); eu.setDowntimeHours(sc.nextDouble());
                    uDao.save(eu);
                    System.out.println("Usage saved.");
                    break;

                case 9: // Safety incident
                    SafetyIncident si = new SafetyIncident();
                    System.out.print("Incident ID: "); si.setIncidentId(sc.nextInt());
                    System.out.print("Mine ID: "); si.setMineId(sc.nextInt());
                    System.out.print("Equip ID (0 if none): "); int ei = sc.nextInt();
                    if (ei != 0) si.setEquipmentId(ei);
                    System.out.print("Worker ID (0 if none): "); int wi = sc.nextInt();
                    if (wi != 0) si.setWorkerId(wi);
                    System.out.print("Date: "); si.setIncidentDate(LocalDate.parse(sc.next()));
                    System.out.print("Type: "); si.setType(sc.next());
                    System.out.print("Severity: "); si.setSeverity(sc.nextInt());
                    System.out.print("Cost: "); si.setCost(sc.nextDouble());
                    si.setStatus("OPEN");
                    siDao.save(si);
                    System.out.println("Incident logged.");
                    break;

                case 10:
                    System.out.print("Incident ID to close: ");
                    siDao.closeIncident(sc.nextInt());
                    System.out.println("Incident closed.");
                    break;

                case 11:
                    System.out.println("Bye!");
                    sc.close();
                    return;
            }
        }
    }
}
