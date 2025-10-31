package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: ListFieldSchema.java */
/* loaded from: classes.dex */
public abstract class e0 {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3095a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final b f3096b = new b();

    /* compiled from: ListFieldSchema.java */
    /* loaded from: classes.dex */
    public static final class a extends e0 {

        /* renamed from: c, reason: collision with root package name */
        public static final Class<?> f3097c = Collections.unmodifiableList(Collections.emptyList()).getClass();

        /* JADX WARN: Multi-variable type inference failed */
        public static List d(Object obj, int i10, long j10) {
            c0 c0Var;
            List arrayList;
            List list = (List) m1.n(j10, obj);
            if (list.isEmpty()) {
                if (list instanceof d0) {
                    arrayList = new c0(i10);
                } else if ((list instanceof x0) && (list instanceof y.c)) {
                    arrayList = ((y.c) list).c(i10);
                } else {
                    arrayList = new ArrayList(i10);
                }
                m1.u(obj, j10, arrayList);
                return arrayList;
            }
            if (f3097c.isAssignableFrom(list.getClass())) {
                ArrayList arrayList2 = new ArrayList(list.size() + i10);
                arrayList2.addAll(list);
                m1.u(obj, j10, arrayList2);
                c0Var = arrayList2;
            } else if (list instanceof l1) {
                c0 c0Var2 = new c0(list.size() + i10);
                c0Var2.addAll((l1) list);
                m1.u(obj, j10, c0Var2);
                c0Var = c0Var2;
            } else {
                if ((list instanceof x0) && (list instanceof y.c)) {
                    y.c cVar = (y.c) list;
                    if (!cVar.g()) {
                        y.c c10 = cVar.c(list.size() + i10);
                        m1.u(obj, j10, c10);
                        return c10;
                    }
                    return list;
                }
                return list;
            }
            return c0Var;
        }

        @Override // androidx.datastore.preferences.protobuf.e0
        public final void a(long j10, Object obj) {
            Object unmodifiableList;
            List list = (List) m1.n(j10, obj);
            if (list instanceof d0) {
                unmodifiableList = ((d0) list).e();
            } else {
                if (f3097c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof x0) && (list instanceof y.c)) {
                    y.c cVar = (y.c) list;
                    if (cVar.g()) {
                        cVar.b();
                        return;
                    }
                    return;
                }
                unmodifiableList = Collections.unmodifiableList(list);
            }
            m1.u(obj, j10, unmodifiableList);
        }

        @Override // androidx.datastore.preferences.protobuf.e0
        public final void b(Object obj, long j10, Object obj2) {
            List list = (List) m1.n(j10, obj2);
            List d5 = d(obj, list.size(), j10);
            int size = d5.size();
            int size2 = list.size();
            if (size > 0 && size2 > 0) {
                d5.addAll(list);
            }
            if (size > 0) {
                list = d5;
            }
            m1.u(obj, j10, list);
        }

        @Override // androidx.datastore.preferences.protobuf.e0
        public final List c(long j10, Object obj) {
            return d(obj, 10, j10);
        }
    }

    /* compiled from: ListFieldSchema.java */
    /* loaded from: classes.dex */
    public static final class b extends e0 {
        @Override // androidx.datastore.preferences.protobuf.e0
        public final void a(long j10, Object obj) {
            ((y.c) m1.n(j10, obj)).b();
        }

        @Override // androidx.datastore.preferences.protobuf.e0
        public final void b(Object obj, long j10, Object obj2) {
            y.c cVar = (y.c) m1.n(j10, obj);
            y.c cVar2 = (y.c) m1.n(j10, obj2);
            int size = cVar.size();
            int size2 = cVar2.size();
            if (size > 0 && size2 > 0) {
                if (!cVar.g()) {
                    cVar = cVar.c(size2 + size);
                }
                cVar.addAll(cVar2);
            }
            if (size > 0) {
                cVar2 = cVar;
            }
            m1.u(obj, j10, cVar2);
        }

        @Override // androidx.datastore.preferences.protobuf.e0
        public final List c(long j10, Object obj) {
            int i10;
            y.c cVar = (y.c) m1.n(j10, obj);
            if (!cVar.g()) {
                int size = cVar.size();
                if (size == 0) {
                    i10 = 10;
                } else {
                    i10 = size * 2;
                }
                y.c c10 = cVar.c(i10);
                m1.u(obj, j10, c10);
                return c10;
            }
            return cVar;
        }
    }

    public abstract void a(long j10, Object obj);

    public abstract void b(Object obj, long j10, Object obj2);

    public abstract List c(long j10, Object obj);
}
