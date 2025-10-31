package com.google.protobuf;

import com.google.protobuf.w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: ListFieldSchema.java */
/* loaded from: classes2.dex */
public abstract class d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final a f10340a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final b f10341b = new b();

    /* compiled from: ListFieldSchema.java */
    /* loaded from: classes2.dex */
    public static final class a extends d0 {

        /* renamed from: c, reason: collision with root package name */
        public static final Class<?> f10342c = Collections.unmodifiableList(Collections.emptyList()).getClass();

        /* JADX WARN: Multi-variable type inference failed */
        public static List d(Object obj, int i10, long j10) {
            b0 b0Var;
            List arrayList;
            List list = (List) l1.o(j10, obj);
            if (list.isEmpty()) {
                if (list instanceof c0) {
                    arrayList = new b0(i10);
                } else if ((list instanceof w0) && (list instanceof w.e)) {
                    arrayList = ((w.e) list).c(i10);
                } else {
                    arrayList = new ArrayList(i10);
                }
                l1.v(obj, j10, arrayList);
                return arrayList;
            }
            if (f10342c.isAssignableFrom(list.getClass())) {
                ArrayList arrayList2 = new ArrayList(list.size() + i10);
                arrayList2.addAll(list);
                l1.v(obj, j10, arrayList2);
                b0Var = arrayList2;
            } else if (list instanceof k1) {
                b0 b0Var2 = new b0(list.size() + i10);
                b0Var2.addAll((k1) list);
                l1.v(obj, j10, b0Var2);
                b0Var = b0Var2;
            } else {
                if ((list instanceof w0) && (list instanceof w.e)) {
                    w.e eVar = (w.e) list;
                    if (!eVar.g()) {
                        w.e c10 = eVar.c(list.size() + i10);
                        l1.v(obj, j10, c10);
                        return c10;
                    }
                    return list;
                }
                return list;
            }
            return b0Var;
        }

        @Override // com.google.protobuf.d0
        public final void a(long j10, Object obj) {
            Object unmodifiableList;
            List list = (List) l1.o(j10, obj);
            if (list instanceof c0) {
                unmodifiableList = ((c0) list).e();
            } else {
                if (f10342c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof w0) && (list instanceof w.e)) {
                    w.e eVar = (w.e) list;
                    if (eVar.g()) {
                        eVar.b();
                        return;
                    }
                    return;
                }
                unmodifiableList = Collections.unmodifiableList(list);
            }
            l1.v(obj, j10, unmodifiableList);
        }

        @Override // com.google.protobuf.d0
        public final void b(Object obj, long j10, Object obj2) {
            List list = (List) l1.o(j10, obj2);
            List d5 = d(obj, list.size(), j10);
            int size = d5.size();
            int size2 = list.size();
            if (size > 0 && size2 > 0) {
                d5.addAll(list);
            }
            if (size > 0) {
                list = d5;
            }
            l1.v(obj, j10, list);
        }

        @Override // com.google.protobuf.d0
        public final List c(long j10, Object obj) {
            return d(obj, 10, j10);
        }
    }

    /* compiled from: ListFieldSchema.java */
    /* loaded from: classes2.dex */
    public static final class b extends d0 {
        @Override // com.google.protobuf.d0
        public final void a(long j10, Object obj) {
            ((w.e) l1.o(j10, obj)).b();
        }

        @Override // com.google.protobuf.d0
        public final void b(Object obj, long j10, Object obj2) {
            w.e eVar = (w.e) l1.o(j10, obj);
            w.e eVar2 = (w.e) l1.o(j10, obj2);
            int size = eVar.size();
            int size2 = eVar2.size();
            if (size > 0 && size2 > 0) {
                if (!eVar.g()) {
                    eVar = eVar.c(size2 + size);
                }
                eVar.addAll(eVar2);
            }
            if (size > 0) {
                eVar2 = eVar;
            }
            l1.v(obj, j10, eVar2);
        }

        @Override // com.google.protobuf.d0
        public final List c(long j10, Object obj) {
            int i10;
            w.e eVar = (w.e) l1.o(j10, obj);
            if (!eVar.g()) {
                int size = eVar.size();
                if (size == 0) {
                    i10 = 10;
                } else {
                    i10 = size * 2;
                }
                w.e c10 = eVar.c(i10);
                l1.v(obj, j10, c10);
                return c10;
            }
            return eVar;
        }
    }

    public abstract void a(long j10, Object obj);

    public abstract void b(Object obj, long j10, Object obj2);

    public abstract List c(long j10, Object obj);
}
