
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.TreeMap;

public class Main {

    public static void main(String[] args) {

        System.out.println("BPR215 Odev 4 | Berrak Su Ozcan | 250053422");

        // 1. Ariza taleplerini olusturma
        List<FaultTicket> tickets = new ArrayList<>();

        tickets.add(new FaultTicket("Kestel", "Trafo arizasi", 1));
        tickets.add(new FaultTicket("Oba", "Sokak lambasi yanmiyor", 3));
        tickets.add(new FaultTicket("Avsallar", "Su borusu patladi", 1));
        tickets.add(new FaultTicket("Tosmur", "Elektrik kesintisi", 2));
        tickets.add(new FaultTicket("Konakli", "Sinyal diregi egildi", 2));
        tickets.add(new FaultTicket("Mahmutlar", "Kablo koptu", 1));
        tickets.add(new FaultTicket("Cikcilli", "Sayac arizasi", 3));
        tickets.add(new FaultTicket("Turkler", "Pano yangini riski", 1));

        System.out.println("\n--- ARIZA TALEPLERI ---");

        for (FaultTicket ticket : tickets) {
            System.out.println(ticket);
        }

        // 2. Kendi MinHeap ve Java PriorityQueue karsilastirmasi
        MinHeap<FaultTicket> customHeap = new MinHeap<>();
        PriorityQueue<FaultTicket> javaQueue = new PriorityQueue<>();

        for (FaultTicket ticket : tickets) {
            customHeap.insert(ticket);
            javaQueue.add(ticket);
        }

        System.out.println("\n--- MINHEAP VE PRIORITYQUEUE KARSILASTIRMASI ---");

        boolean sameOrder = true;

        while (!customHeap.isEmpty() && !javaQueue.isEmpty()) {

            FaultTicket customTicket = customHeap.removeMin();
            FaultTicket javaTicket = javaQueue.poll();

            System.out.println("MinHeap: " + customTicket
                    + " | PriorityQueue: " + javaTicket);

            if (customTicket.getTicketNo() != javaTicket.getTicketNo()) {
                sameOrder = false;
            }
        }

        System.out.println("Siralamalar ayni mi? " + sameOrder);

        // Ayni 8 talep nesnesini heap'e yeniden ekleme
        for (FaultTicket ticket : tickets) {
            customHeap.insert(ticket);
        }

        // 3. Mahalle grafinin kurulmasi
        NeighborhoodGraph graph = new NeighborhoodGraph();

        graph.addNeighborhood("Saray");
        graph.addNeighborhood("Kadipasa");
        graph.addNeighborhood("Oba");
        graph.addNeighborhood("Cikcilli");
        graph.addNeighborhood("Tosmur");
        graph.addNeighborhood("Kestel");
        graph.addNeighborhood("Mahmutlar");
        graph.addNeighborhood("Konakli");
        graph.addNeighborhood("Turkler");
        graph.addNeighborhood("Avsallar");

        graph.addRoad("Saray", "Kadipasa");
        graph.addRoad("Saray", "Oba");
        graph.addRoad("Saray", "Cikcilli");
        graph.addRoad("Kadipasa", "Konakli");
        graph.addRoad("Konakli", "Turkler");
        graph.addRoad("Turkler", "Avsallar");
        graph.addRoad("Oba", "Cikcilli");
        graph.addRoad("Oba", "Tosmur");
        graph.addRoad("Tosmur", "Kestel");
        graph.addRoad("Kestel", "Mahmutlar");
        graph.addRoad("Cikcilli", "Kestel");

        // BFS ve DFS
        System.out.println("\n--- GRAF GEZINME SONUCLARI ---");

        System.out.println("BFS Sirasi: " + graph.bfsOrder("Saray"));
        System.out.println("DFS Sirasi: " + graph.dfsOrder("Saray"));

        // Yol kapanmadan once en kisa yollar
        System.out.println("\n--- YOL KAPANMADAN ONCE ---");

        System.out.println("Saray - Mahmutlar: "
                + graph.shortestPath("Saray", "Mahmutlar"));

        System.out.println("Saray - Avsallar: "
                + graph.shortestPath("Saray", "Avsallar"));

        // 4. Gunluk simulasyon
        System.out.println("\n--- SAHA EKIBI SIMULASYONU ---");

        String teamLocation = "Saray";

        int totalRoads = 0;
        int completedTickets = 0;

        List<FaultTicket> postponedTickets = new ArrayList<>();

        while (!customHeap.isEmpty()) {

            FaultTicket currentTicket = customHeap.removeMin();

            System.out.println("\nIslenen talep: " + currentTicket);

            List<String> route = graph.shortestPath(
                    teamLocation,
                    currentTicket.getNeighborhood()
            );

            if (route.isEmpty()) {

                System.out.println("Ulasilamiyor, ertelendi: "
                        + currentTicket);

                postponedTickets.add(currentTicket);

            } else {

                int roadCount = route.size() - 1;

                System.out.println("Rota: " + route);
                System.out.println("Gecilen yol sayisi: " + roadCount);

                totalRoads += roadCount;
                teamLocation = currentTicket.getNeighborhood();

                completedTickets++;

                System.out.println("Ekibin yeni konumu: " + teamLocation);
            }

            // Ilk talep tamamlandiktan sonra yollar kapatilir
            if (completedTickets == 1) {

                System.out.println("\n!!! YOL KAPANMASI !!!");

                graph.removeRoad("Turkler", "Avsallar");
                graph.removeRoad("Cikcilli", "Kestel");

                System.out.println("Turkler - Avsallar yolu kapatildi.");
                System.out.println("Cikcilli - Kestel yolu kapatildi.");

                System.out.println("Kapanma sonrasi Saray - Mahmutlar: "
                        + graph.shortestPath("Saray", "Mahmutlar"));
            }
        }

        // 5. Gun sonu raporu
        System.out.println("\n--- GUN SONU RAPORU ---");

        System.out.println("Ekibin toplam gectigi yol sayisi: "
                + totalRoads);

        System.out.println("Ertelenen talepler:");

        if (postponedTickets.isEmpty()) {
            System.out.println("Ertelenen talep bulunmamaktadir.");
        } else {
            for (FaultTicket ticket : postponedTickets) {
                System.out.println(ticket);
            }
        }

        // Onceliklere gore talep sayilari
        Map<Integer, Integer> priorityCounts = new TreeMap<>();

        for (FaultTicket ticket : tickets) {

            int priority = ticket.getPriority();

            priorityCounts.put(
                    priority,
                    priorityCounts.getOrDefault(priority, 0) + 1
            );
        }

        System.out.println("\nOnceliklere gore talep sayilari:");

        for (Map.Entry<Integer, Integer> entry
                : priorityCounts.entrySet()) {

            System.out.println("Oncelik " + entry.getKey()
                    + ": " + entry.getValue() + " talep");
        }

        System.out.println("\n--- PROGRAM TAMAMLANDI ---");

    }
}
