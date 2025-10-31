package h7;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: LruCache.java */
/* loaded from: classes.dex */
public class g<T, Y> {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f15609a = new LinkedHashMap(100, 0.75f, true);

    /* renamed from: b, reason: collision with root package name */
    public final long f15610b;

    /* renamed from: c, reason: collision with root package name */
    public long f15611c;

    public g(long j10) {
        this.f15610b = j10;
    }

    public int a(Y y10) {
        return 1;
    }

    public final synchronized Y c(@NonNull T t7, Y y10) {
        long a10 = a(y10);
        if (a10 >= this.f15610b) {
            b(t7, y10);
            return null;
        }
        if (y10 != null) {
            this.f15611c += a10;
        }
        Y y11 = (Y) this.f15609a.put(t7, y10);
        if (y11 != null) {
            this.f15611c -= a(y11);
            if (!y11.equals(y10)) {
                b(t7, y11);
            }
        }
        d(this.f15610b);
        return y11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void d(long j10) {
        while (this.f15611c > j10) {
            Iterator it = this.f15609a.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            Object value = entry.getValue();
            this.f15611c -= a(value);
            Object key = entry.getKey();
            it.remove();
            b(key, value);
        }
    }

    public void b(@NonNull T t7, Y y10) {
    }
}
