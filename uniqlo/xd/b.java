package xd;

import java.util.NoSuchElementException;

/* compiled from: AbstractIterator.java */
/* loaded from: classes2.dex */
public abstract class b<T> extends z0<T> {

    /* renamed from: a, reason: collision with root package name */
    public EnumC0513b f35336a = EnumC0513b.NOT_READY;

    /* renamed from: b, reason: collision with root package name */
    public T f35337b;

    /* compiled from: AbstractIterator.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f35338a;

        static {
            int[] iArr = new int[EnumC0513b.values().length];
            f35338a = iArr;
            try {
                iArr[EnumC0513b.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f35338a[EnumC0513b.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: AbstractIterator.java */
    /* renamed from: xd.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public enum EnumC0513b {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    public abstract T a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        boolean z10;
        EnumC0513b enumC0513b = this.f35336a;
        EnumC0513b enumC0513b2 = EnumC0513b.FAILED;
        if (enumC0513b != enumC0513b2) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.E(z10);
        int i10 = a.f35338a[this.f35336a.ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            return true;
        }
        this.f35336a = enumC0513b2;
        this.f35337b = a();
        if (this.f35336a == EnumC0513b.DONE) {
            return false;
        }
        this.f35336a = EnumC0513b.READY;
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (hasNext()) {
            this.f35336a = EnumC0513b.NOT_READY;
            T t7 = this.f35337b;
            this.f35337b = null;
            return t7;
        }
        throw new NoSuchElementException();
    }
}
