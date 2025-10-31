package pt;

import com.google.android.gms.common.api.a;

/* compiled from: LongHashMap.java */
/* loaded from: classes2.dex */
public final class b<T> {

    /* renamed from: d, reason: collision with root package name */
    public volatile int f27970d;

    /* renamed from: b, reason: collision with root package name */
    public int f27968b = 16;

    /* renamed from: c, reason: collision with root package name */
    public int f27969c = 21;

    /* renamed from: a, reason: collision with root package name */
    public a<T>[] f27967a = new a[16];

    /* compiled from: LongHashMap.java */
    /* loaded from: classes2.dex */
    public static final class a<T> {

        /* renamed from: a, reason: collision with root package name */
        public final long f27971a;

        /* renamed from: b, reason: collision with root package name */
        public T f27972b;

        /* renamed from: c, reason: collision with root package name */
        public a<T> f27973c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(long j10, Class cls, a aVar) {
            this.f27971a = j10;
            this.f27972b = cls;
            this.f27973c = aVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(long j10, Class cls) {
        int i10 = ((((int) (j10 >>> 32)) ^ ((int) j10)) & a.e.API_PRIORITY_OTHER) % this.f27968b;
        a<T> aVar = this.f27967a[i10];
        for (a<T> aVar2 = aVar; aVar2 != null; aVar2 = aVar2.f27973c) {
            if (aVar2.f27971a == j10) {
                aVar2.f27972b = cls;
                return;
            }
        }
        this.f27967a[i10] = new a<>(j10, cls, aVar);
        this.f27970d++;
        if (this.f27970d > this.f27969c) {
            int i11 = this.f27968b * 2;
            a<T>[] aVarArr = new a[i11];
            for (a<T> aVar3 : this.f27967a) {
                while (aVar3 != null) {
                    long j11 = aVar3.f27971a;
                    int i12 = ((((int) j11) ^ ((int) (j11 >>> 32))) & a.e.API_PRIORITY_OTHER) % i11;
                    a<T> aVar4 = aVar3.f27973c;
                    aVar3.f27973c = aVarArr[i12];
                    aVarArr[i12] = aVar3;
                    aVar3 = aVar4;
                }
            }
            this.f27967a = aVarArr;
            this.f27968b = i11;
            this.f27969c = (i11 * 4) / 3;
        }
    }
}
