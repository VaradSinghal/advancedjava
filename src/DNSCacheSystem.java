import java.util.*;

class DNSEntry {

    String ip;
    long expiry;

    DNSEntry(String ip, long ttl) {
        this.ip = ip;
        this.expiry = System.currentTimeMillis() + ttl;
    }

    boolean isExpired() {
        return System.currentTimeMillis() > expiry;
    }
}

public class DNSCacheSystem {

    HashMap<String, DNSEntry> cache = new HashMap<>();

    public String resolve(String domain) {

        if (cache.containsKey(domain)) {

            DNSEntry entry = cache.get(domain);

            if (!entry.isExpired()) {
                return "Cache HIT: " + entry.ip;
            }
        }

        String ip = queryUpstream(domain);
        cache.put(domain, new DNSEntry(ip, 5000));

        return "Cache MISS: " + ip;
    }

    private String queryUpstream(String domain) {
        return "192.168.1." + new Random().nextInt(255);
    }

    public static void main(String[] args) {

        DNSCacheSystem dns = new DNSCacheSystem();

        System.out.println(dns.resolve("google.com"));
        System.out.println(dns.resolve("google.com"));
    }
}