package pt;

import java.util.AbstractSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: MultimapSet.java */
/* loaded from: classes2.dex */
public final class c<K, V> extends pt.a<K, V, Set<V>> {

    /* renamed from: b, reason: collision with root package name */
    public final b f27974b;

    /* compiled from: MultimapSet.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f27975a;

        static {
            int[] iArr = new int[b.values().length];
            f27975a = iArr;
            try {
                iArr[b.REGULAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27975a[b.THREAD_SAFE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: MultimapSet.java */
    /* loaded from: classes2.dex */
    public enum b {
        REGULAR,
        THREAD_SAFE
    }

    public c(HashMap hashMap, b bVar) {
        super(hashMap);
        this.f27974b = bVar;
    }

    @Override // pt.a
    public final AbstractSet a() {
        int[] iArr = a.f27975a;
        b bVar = this.f27974b;
        int i10 = iArr[bVar.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return new CopyOnWriteArraySet();
            }
            throw new IllegalStateException("Unknown set type: " + bVar);
        }
        return new HashSet();
    }
}
