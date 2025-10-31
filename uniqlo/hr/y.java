package hr;

import java.util.Objects;

/* compiled from: ObservableFromArray.java */
/* loaded from: classes2.dex */
public final class y<T> extends wq.j<T> {

    /* renamed from: a, reason: collision with root package name */
    public final T[] f16567a;

    /* compiled from: ObservableFromArray.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends cr.c<T> {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super T> f16568a;

        /* renamed from: b, reason: collision with root package name */
        public final T[] f16569b;

        /* renamed from: c, reason: collision with root package name */
        public int f16570c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f16571d;

        /* renamed from: e, reason: collision with root package name */
        public volatile boolean f16572e;

        public a(wq.n<? super T> nVar, T[] tArr) {
            this.f16568a = nVar;
            this.f16569b = tArr;
        }

        @Override // br.f
        public final void clear() {
            this.f16570c = this.f16569b.length;
        }

        @Override // xq.b
        public final void dispose() {
            this.f16572e = true;
        }

        @Override // br.f
        public final boolean isEmpty() {
            if (this.f16570c == this.f16569b.length) {
                return true;
            }
            return false;
        }

        @Override // br.f
        public final T poll() {
            int i10 = this.f16570c;
            T[] tArr = this.f16569b;
            if (i10 != tArr.length) {
                this.f16570c = i10 + 1;
                T t7 = tArr[i10];
                Objects.requireNonNull(t7, "The array element is null");
                return t7;
            }
            return null;
        }

        @Override // br.c
        public final int requestFusion(int i10) {
            if ((i10 & 1) != 0) {
                this.f16571d = true;
                return 1;
            }
            return 0;
        }
    }

    public y(T[] tArr) {
        this.f16567a = tArr;
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        T[] tArr = this.f16567a;
        a aVar = new a(nVar, tArr);
        nVar.b(aVar);
        if (aVar.f16571d) {
            return;
        }
        int length = tArr.length;
        for (int i10 = 0; i10 < length && !aVar.f16572e; i10++) {
            T t7 = tArr[i10];
            if (t7 == null) {
                aVar.f16568a.onError(new NullPointerException(androidx.activity.b.c("The element at index ", i10, " is null")));
                return;
            }
            aVar.f16568a.c(t7);
        }
        if (!aVar.f16572e) {
            aVar.f16568a.a();
        }
    }
}
