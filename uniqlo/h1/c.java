package h1;

import java.util.ArrayList;

/* compiled from: CallbackRegistry.java */
/* loaded from: classes.dex */
public class c<C, T, A> implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f15057a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public long f15058b = 0;

    /* renamed from: c, reason: collision with root package name */
    public long[] f15059c;

    /* renamed from: d, reason: collision with root package name */
    public int f15060d;

    /* renamed from: e, reason: collision with root package name */
    public final a<C, T, A> f15061e;

    /* compiled from: CallbackRegistry.java */
    /* loaded from: classes.dex */
    public static abstract class a<C, T, A> {
        public abstract void a(int i10, Object obj, Object obj2, Object obj3);
    }

    public c(a<C, T, A> aVar) {
        this.f15061e = aVar;
    }

    public final synchronized void b(C c10) {
        if (c10 != null) {
            int lastIndexOf = this.f15057a.lastIndexOf(c10);
            if (lastIndexOf < 0 || c(lastIndexOf)) {
                this.f15057a.add(c10);
            }
        } else {
            throw new IllegalArgumentException("callback cannot be null");
        }
    }

    public final boolean c(int i10) {
        int i11;
        if (i10 < 64) {
            if (((1 << i10) & this.f15058b) != 0) {
                return true;
            }
            return false;
        }
        long[] jArr = this.f15059c;
        if (jArr == null || (i11 = (i10 / 64) - 1) >= jArr.length) {
            return false;
        }
        if (((1 << (i10 % 64)) & jArr[i11]) != 0) {
            return true;
        }
        return false;
    }

    public final Object clone() {
        c cVar;
        CloneNotSupportedException e10;
        synchronized (this) {
            try {
                cVar = (c) super.clone();
                try {
                    cVar.f15058b = 0L;
                    cVar.f15059c = null;
                    cVar.f15060d = 0;
                    cVar.f15057a = new ArrayList();
                    int size = this.f15057a.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (!c(i10)) {
                            cVar.f15057a.add(this.f15057a.get(i10));
                        }
                    }
                } catch (CloneNotSupportedException e11) {
                    e10 = e11;
                    e10.printStackTrace();
                    return cVar;
                }
            } catch (CloneNotSupportedException e12) {
                cVar = null;
                e10 = e12;
            }
        }
        return cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized void d(int i10, Object obj, Object obj2) {
        this.f15060d++;
        int size = this.f15057a.size();
        long[] jArr = this.f15059c;
        int length = jArr == null ? -1 : jArr.length - 1;
        f(obj, i10, length, obj2);
        e(obj, i10, obj2, (length + 2) * 64, size, 0L);
        int i11 = this.f15060d - 1;
        this.f15060d = i11;
        if (i11 == 0) {
            long[] jArr2 = this.f15059c;
            long j10 = Long.MIN_VALUE;
            if (jArr2 != null) {
                for (int length2 = jArr2.length - 1; length2 >= 0; length2--) {
                    long j11 = this.f15059c[length2];
                    if (j11 != 0) {
                        int i12 = (length2 + 1) * 64;
                        long j12 = Long.MIN_VALUE;
                        for (int i13 = (i12 + 64) - 1; i13 >= i12; i13--) {
                            if ((j11 & j12) != 0) {
                                this.f15057a.remove(i13);
                            }
                            j12 >>>= 1;
                        }
                        this.f15059c[length2] = 0;
                    }
                }
            }
            long j13 = this.f15058b;
            if (j13 != 0) {
                for (int i14 = 63; i14 >= 0; i14--) {
                    if ((j13 & j10) != 0) {
                        this.f15057a.remove(i14);
                    }
                    j10 >>>= 1;
                }
                this.f15058b = 0L;
            }
        }
    }

    public final void e(T t7, int i10, A a10, int i11, int i12, long j10) {
        long j11 = 1;
        while (i11 < i12) {
            if ((j10 & j11) == 0) {
                this.f15061e.a(i10, this.f15057a.get(i11), t7, a10);
            }
            j11 <<= 1;
            i11++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(Object obj, int i10, int i11, Object obj2) {
        if (i11 < 0) {
            e(obj, i10, obj2, 0, Math.min(64, this.f15057a.size()), this.f15058b);
            return;
        }
        long j10 = this.f15059c[i11];
        int i12 = (i11 + 1) * 64;
        int min = Math.min(this.f15057a.size(), i12 + 64);
        f(obj, i10, i11 - 1, obj2);
        e(obj, i10, obj2, i12, min, j10);
    }

    public final synchronized void g(C c10) {
        if (this.f15060d == 0) {
            this.f15057a.remove(c10);
        } else {
            int lastIndexOf = this.f15057a.lastIndexOf(c10);
            if (lastIndexOf >= 0) {
                i(lastIndexOf);
            }
        }
    }

    public final void i(int i10) {
        if (i10 < 64) {
            this.f15058b = (1 << i10) | this.f15058b;
            return;
        }
        int i11 = (i10 / 64) - 1;
        long[] jArr = this.f15059c;
        if (jArr == null) {
            this.f15059c = new long[this.f15057a.size() / 64];
        } else if (jArr.length <= i11) {
            long[] jArr2 = new long[this.f15057a.size() / 64];
            long[] jArr3 = this.f15059c;
            System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
            this.f15059c = jArr2;
        }
        long j10 = 1 << (i10 % 64);
        long[] jArr4 = this.f15059c;
        jArr4[i11] = j10 | jArr4[i11];
    }
}
