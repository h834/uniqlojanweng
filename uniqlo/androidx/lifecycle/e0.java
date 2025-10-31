package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q4.c;

/* compiled from: SavedStateHandle.kt */
/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public static final Class<? extends Object>[] f3708f = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f3709a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f3710b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f3711c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f3712d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final c.b f3713e;

    /* compiled from: SavedStateHandle.kt */
    /* loaded from: classes.dex */
    public static final class a {
        @NotNull
        public static e0 a(Bundle bundle, Bundle bundle2) {
            boolean z10;
            if (bundle == null) {
                if (bundle2 == null) {
                    return new e0();
                }
                HashMap hashMap = new HashMap();
                for (String key : bundle2.keySet()) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    hashMap.put(key, bundle2.get(key));
                }
                return new e0(hashMap);
            }
            ClassLoader classLoader = e0.class.getClassLoader();
            Intrinsics.c(classLoader);
            bundle.setClassLoader(classLoader);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
            if (parcelableArrayList != null && parcelableArrayList2 != null && parcelableArrayList.size() == parcelableArrayList2.size()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size = parcelableArrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj = parcelableArrayList.get(i10);
                    Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.String");
                    linkedHashMap.put((String) obj, parcelableArrayList2.get(i10));
                }
                return new e0(linkedHashMap);
            }
            throw new IllegalStateException("Invalid bundle passed as restored state".toString());
        }
    }

    public e0(@NotNull HashMap initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f3709a = linkedHashMap;
        this.f3710b = new LinkedHashMap();
        this.f3711c = new LinkedHashMap();
        this.f3712d = new LinkedHashMap();
        this.f3713e = new androidx.activity.g(this, 1);
        linkedHashMap.putAll(initialState);
    }

    public static Bundle a(e0 this$0) {
        x xVar;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Iterator it = zr.l0.j(this$0.f3710b).entrySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            LinkedHashMap linkedHashMap = this$0.f3709a;
            boolean z10 = true;
            if (hasNext) {
                Map.Entry entry = (Map.Entry) it.next();
                String key = (String) entry.getKey();
                Bundle a10 = ((c.b) entry.getValue()).a();
                Intrinsics.checkNotNullParameter(key, "key");
                if (a10 != null) {
                    Class<? extends Object>[] clsArr = f3708f;
                    int i10 = 0;
                    while (true) {
                        if (i10 < 29) {
                            Class<? extends Object> cls = clsArr[i10];
                            Intrinsics.c(cls);
                            if (cls.isInstance(a10)) {
                                break;
                            }
                            i10++;
                        } else {
                            z10 = false;
                            break;
                        }
                    }
                }
                if (z10) {
                    Object obj = this$0.f3711c.get(key);
                    if (obj instanceof x) {
                        xVar = (x) obj;
                    } else {
                        xVar = null;
                    }
                    if (xVar != null) {
                        xVar.h(a10);
                    } else {
                        linkedHashMap.put(key, a10);
                    }
                    zs.p pVar = (zs.p) this$0.f3712d.get(key);
                    if (pVar != null) {
                        pVar.setValue(a10);
                    }
                } else {
                    StringBuilder sb2 = new StringBuilder("Can't put value with type ");
                    Intrinsics.c(a10);
                    sb2.append(a10.getClass());
                    sb2.append(" into saved state");
                    throw new IllegalArgumentException(sb2.toString());
                }
            } else {
                Set<String> keySet = linkedHashMap.keySet();
                ArrayList arrayList = new ArrayList(keySet.size());
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                for (String str : keySet) {
                    arrayList.add(str);
                    arrayList2.add(linkedHashMap.get(str));
                }
                return r0.d.a(new Pair("keys", arrayList), new Pair("values", arrayList2));
            }
        }
    }

    public e0() {
        this.f3709a = new LinkedHashMap();
        this.f3710b = new LinkedHashMap();
        this.f3711c = new LinkedHashMap();
        this.f3712d = new LinkedHashMap();
        this.f3713e = new androidx.fragment.app.g0(this, 1);
    }
}
