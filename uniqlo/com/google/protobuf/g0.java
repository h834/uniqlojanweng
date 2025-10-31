package com.google.protobuf;

/* compiled from: MapEntryLite.java */
/* loaded from: classes2.dex */
public final class g0<K, V> {

    /* renamed from: a, reason: collision with root package name */
    public final a<K, V> f10385a;

    /* renamed from: b, reason: collision with root package name */
    public final K f10386b = "";

    /* renamed from: c, reason: collision with root package name */
    public final V f10387c;

    /* compiled from: MapEntryLite.java */
    /* loaded from: classes2.dex */
    public static class a<K, V> {

        /* renamed from: a, reason: collision with root package name */
        public final o1 f10388a;

        /* renamed from: b, reason: collision with root package name */
        public final K f10389b = "";

        /* renamed from: c, reason: collision with root package name */
        public final o1 f10390c;

        /* renamed from: d, reason: collision with root package name */
        public final V f10391d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(o1 o1Var, o1 o1Var2, Object obj) {
            this.f10388a = o1Var;
            this.f10390c = o1Var2;
            this.f10391d = obj;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g0(o1 o1Var, o1 o1Var2, Object obj) {
        this.f10385a = new a<>(o1Var, o1Var2, obj);
        this.f10387c = obj;
    }

    public static <K, V> int a(a<K, V> aVar, K k10, V v4) {
        return q.b(aVar.f10390c, 2, v4) + q.b(aVar.f10388a, 1, k10);
    }
}
