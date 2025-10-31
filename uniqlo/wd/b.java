package wd;

import java.util.Iterator;
import java.util.NoSuchElementException;
import wd.p;

/* compiled from: AbstractIterator.java */
/* loaded from: classes2.dex */
public abstract class b<T> implements Iterator<T> {

    /* renamed from: a, reason: collision with root package name */
    public EnumC0497b f34160a = EnumC0497b.NOT_READY;

    /* renamed from: b, reason: collision with root package name */
    public String f34161b;

    /* compiled from: AbstractIterator.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34162a;

        static {
            int[] iArr = new int[EnumC0497b.values().length];
            f34162a = iArr;
            try {
                iArr[EnumC0497b.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34162a[EnumC0497b.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: AbstractIterator.java */
    /* renamed from: wd.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public enum EnumC0497b {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        boolean z10;
        String str;
        int a10;
        CharSequence charSequence;
        c cVar;
        EnumC0497b enumC0497b = this.f34160a;
        EnumC0497b enumC0497b2 = EnumC0497b.FAILED;
        if (enumC0497b != enumC0497b2) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.E(z10);
        int i10 = a.f34162a[this.f34160a.ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            return true;
        }
        this.f34160a = enumC0497b2;
        p.a aVar = (p.a) this;
        int i11 = aVar.f34196f;
        while (true) {
            int i12 = aVar.f34196f;
            if (i12 != -1) {
                n nVar = (n) aVar;
                a10 = nVar.f34187p.f34188a.a(i12, nVar.f34193c);
                charSequence = aVar.f34193c;
                if (a10 == -1) {
                    a10 = charSequence.length();
                    aVar.f34196f = -1;
                } else {
                    aVar.f34196f = a10 + 1;
                }
                int i13 = aVar.f34196f;
                if (i13 == i11) {
                    int i14 = i13 + 1;
                    aVar.f34196f = i14;
                    if (i14 > charSequence.length()) {
                        aVar.f34196f = -1;
                    }
                } else {
                    while (true) {
                        cVar = aVar.f34194d;
                        if (i11 >= a10 || !cVar.b(charSequence.charAt(i11))) {
                            break;
                        }
                        i11++;
                    }
                    while (a10 > i11) {
                        int i15 = a10 - 1;
                        if (!cVar.b(charSequence.charAt(i15))) {
                            break;
                        }
                        a10 = i15;
                    }
                    if (!aVar.f34195e || i11 != a10) {
                        break;
                    }
                    i11 = aVar.f34196f;
                }
            } else {
                aVar.f34160a = EnumC0497b.DONE;
                str = null;
                break;
            }
        }
        int i16 = aVar.f34197i;
        if (i16 == 1) {
            a10 = charSequence.length();
            aVar.f34196f = -1;
            while (a10 > i11) {
                int i17 = a10 - 1;
                if (!cVar.b(charSequence.charAt(i17))) {
                    break;
                }
                a10 = i17;
            }
        } else {
            aVar.f34197i = i16 - 1;
        }
        str = charSequence.subSequence(i11, a10).toString();
        this.f34161b = str;
        if (this.f34160a == EnumC0497b.DONE) {
            return false;
        }
        this.f34160a = EnumC0497b.READY;
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (hasNext()) {
            this.f34160a = EnumC0497b.NOT_READY;
            T t7 = (T) this.f34161b;
            this.f34161b = null;
            return t7;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
