package w7;

import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MemoryCache.kt */
/* loaded from: classes.dex */
public final class y<V> {

    /* renamed from: a, reason: collision with root package name */
    public final long f34099a = 1200000;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w<String, y<V>.a> f34100b = new w<>(100);

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final HashMap<String, WeakReference<tr.d<V>>> f34101c = new HashMap<>();

    /* compiled from: MemoryCache.kt */
    /* loaded from: classes.dex */
    public final class a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final V f34102a;

        /* renamed from: b, reason: collision with root package name */
        public final long f34103b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ y<V> f34104c;

        public a(@NotNull y yVar, V value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.f34104c = yVar;
            this.f34102a = value;
            this.f34103b = System.currentTimeMillis();
        }
    }

    public y(int i10) {
    }

    @NotNull
    public final tr.d a(@NotNull String key) {
        tr.d<V> dVar;
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap<String, WeakReference<tr.d<V>>> hashMap = this.f34101c;
        WeakReference<tr.d<V>> weakReference = hashMap.get(key);
        V v4 = null;
        if (weakReference != null) {
            dVar = weakReference.get();
        } else {
            dVar = null;
        }
        if (dVar == null) {
            dVar = tr.a.D();
            hashMap.put(key, new WeakReference<>(dVar));
            Intrinsics.checkNotNullExpressionValue(dVar, "run(...)");
        }
        c();
        y<V>.a aVar = this.f34100b.get(key);
        if (aVar != null) {
            v4 = aVar.f34102a;
        }
        if (v4 != null) {
            dVar.c(v4);
        }
        return dVar;
    }

    @NotNull
    public final void b(@NotNull Object value, @NotNull String key) {
        tr.d<V> dVar;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f34100b.put(key, new a(this, value));
        WeakReference<tr.d<V>> weakReference = this.f34101c.get(key);
        if (weakReference != null && (dVar = weakReference.get()) != null) {
            dVar.c(value);
        }
        c();
    }

    public final void c() {
        boolean z10;
        try {
            synchronized (this.f34100b) {
                try {
                    w<String, y<V>.a> wVar = this.f34100b;
                    ArrayList arrayList = new ArrayList();
                    Iterator<Map.Entry<String, y<V>.a>> it = wVar.entrySet().iterator();
                    while (it.hasNext()) {
                        y<V>.a value = it.next().getValue();
                        y<V>.a aVar = value;
                        aVar.getClass();
                        if (System.currentTimeMillis() - aVar.f34103b > aVar.f34104c.f34099a) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (!z10) {
                            value = null;
                        }
                        y<V>.a aVar2 = value;
                        if (aVar2 != null) {
                            arrayList.add(aVar2);
                        }
                    }
                    this.f34100b.values().removeAll(arrayList);
                } finally {
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            Log.e("exception in removeOldEntries", String.valueOf(Unit.f21786a));
        }
    }
}
