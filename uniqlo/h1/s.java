package h1;

import java.util.Map;

/* compiled from: ObservableMap.java */
/* loaded from: classes.dex */
public interface s<K, V> extends Map<K, V> {

    /* compiled from: ObservableMap.java */
    /* loaded from: classes.dex */
    public static abstract class a<T extends s<K, V>, K, V> {
        public abstract void a(s sVar);
    }

    void b(a<? extends s<K, V>, K, V> aVar);

    void c(a<? extends s<K, V>, K, V> aVar);
}
