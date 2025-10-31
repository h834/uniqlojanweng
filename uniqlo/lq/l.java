package lq;

/* compiled from: FlowableFromArray.java */
/* loaded from: classes2.dex */
public final class l<T> extends bq.e<T> {

    /* renamed from: b, reason: collision with root package name */
    public final T[] f22850b;

    /* compiled from: FlowableFromArray.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends c<T> {

        /* renamed from: d, reason: collision with root package name */
        public final iq.a<? super T> f22851d;

        public a(iq.a<? super T> aVar, T[] tArr) {
            super(tArr);
            this.f22851d = aVar;
        }

        @Override // lq.l.c
        public final void a() {
            T[] tArr = this.f22853a;
            int length = tArr.length;
            iq.a<? super T> aVar = this.f22851d;
            for (int i10 = this.f22854b; i10 != length; i10++) {
                if (this.f22855c) {
                    return;
                }
                T t7 = tArr[i10];
                if (t7 == null) {
                    aVar.onError(new NullPointerException("array element is null"));
                    return;
                }
                aVar.e(t7);
            }
            if (this.f22855c) {
                return;
            }
            aVar.a();
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0042, code lost:
        
            r10.f22854b = r2;
            r11 = addAndGet(-r6);
         */
        @Override // lq.l.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void b(long j10) {
            T[] tArr = this.f22853a;
            int length = tArr.length;
            int i10 = this.f22854b;
            iq.a<? super T> aVar = this.f22851d;
            do {
                long j11 = 0;
                while (true) {
                    if (j11 != j10 && i10 != length) {
                        if (this.f22855c) {
                            return;
                        }
                        T t7 = tArr[i10];
                        if (t7 == null) {
                            aVar.onError(new NullPointerException("array element is null"));
                            return;
                        } else {
                            if (aVar.e(t7)) {
                                j11++;
                            }
                            i10++;
                        }
                    } else if (i10 == length) {
                        if (!this.f22855c) {
                            aVar.a();
                            return;
                        }
                        return;
                    } else {
                        j10 = get();
                        if (j11 == j10) {
                            break;
                        }
                    }
                }
            } while (j10 != 0);
        }
    }

    /* compiled from: FlowableFromArray.java */
    /* loaded from: classes2.dex */
    public static final class b<T> extends c<T> {

        /* renamed from: d, reason: collision with root package name */
        public final qt.b<? super T> f22852d;

        public b(qt.b<? super T> bVar, T[] tArr) {
            super(tArr);
            this.f22852d = bVar;
        }

        @Override // lq.l.c
        public final void a() {
            T[] tArr = this.f22853a;
            int length = tArr.length;
            qt.b<? super T> bVar = this.f22852d;
            for (int i10 = this.f22854b; i10 != length; i10++) {
                if (this.f22855c) {
                    return;
                }
                T t7 = tArr[i10];
                if (t7 == null) {
                    bVar.onError(new NullPointerException("array element is null"));
                    return;
                }
                bVar.c(t7);
            }
            if (this.f22855c) {
                return;
            }
            bVar.a();
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x003f, code lost:
        
            r10.f22854b = r2;
            r11 = addAndGet(-r6);
         */
        @Override // lq.l.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void b(long j10) {
            T[] tArr = this.f22853a;
            int length = tArr.length;
            int i10 = this.f22854b;
            qt.b<? super T> bVar = this.f22852d;
            do {
                long j11 = 0;
                while (true) {
                    if (j11 != j10 && i10 != length) {
                        if (this.f22855c) {
                            return;
                        }
                        T t7 = tArr[i10];
                        if (t7 == null) {
                            bVar.onError(new NullPointerException("array element is null"));
                            return;
                        } else {
                            bVar.c(t7);
                            j11++;
                            i10++;
                        }
                    } else if (i10 == length) {
                        if (!this.f22855c) {
                            bVar.a();
                            return;
                        }
                        return;
                    } else {
                        j10 = get();
                        if (j11 == j10) {
                            break;
                        }
                    }
                }
            } while (j10 != 0);
        }
    }

    /* compiled from: FlowableFromArray.java */
    /* loaded from: classes2.dex */
    public static abstract class c<T> extends sq.b<T> {

        /* renamed from: a, reason: collision with root package name */
        public final T[] f22853a;

        /* renamed from: b, reason: collision with root package name */
        public int f22854b;

        /* renamed from: c, reason: collision with root package name */
        public volatile boolean f22855c;

        public c(T[] tArr) {
            this.f22853a = tArr;
        }

        public abstract void a();

        public abstract void b(long j10);

        @Override // qt.c
        public final void cancel() {
            this.f22855c = true;
        }

        @Override // iq.j
        public final void clear() {
            this.f22854b = this.f22853a.length;
        }

        @Override // iq.j
        public final boolean isEmpty() {
            if (this.f22854b == this.f22853a.length) {
                return true;
            }
            return false;
        }

        @Override // iq.j
        public final T poll() {
            int i10 = this.f22854b;
            T[] tArr = this.f22853a;
            if (i10 == tArr.length) {
                return null;
            }
            this.f22854b = i10 + 1;
            T t7 = tArr[i10];
            aj.t.Z(t7, "array element is null");
            return t7;
        }

        @Override // qt.c
        public final void request(long j10) {
            if (sq.g.validate(j10) && fe.b.d(this, j10) == 0) {
                if (j10 == Long.MAX_VALUE) {
                    a();
                } else {
                    b(j10);
                }
            }
        }

        @Override // iq.f
        public final int requestFusion(int i10) {
            return i10 & 1;
        }
    }

    public l(T[] tArr) {
        this.f22850b = tArr;
    }

    @Override // bq.e
    public final void e(qt.b<? super T> bVar) {
        boolean z10 = bVar instanceof iq.a;
        T[] tArr = this.f22850b;
        if (z10) {
            bVar.d(new a((iq.a) bVar, tArr));
        } else {
            bVar.d(new b(bVar, tArr));
        }
    }
}
