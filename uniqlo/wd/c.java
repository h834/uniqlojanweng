package wd;

/* compiled from: CharMatcher.java */
/* loaded from: classes2.dex */
public abstract class c implements k<Character> {

    /* compiled from: CharMatcher.java */
    /* loaded from: classes2.dex */
    public static abstract class a extends c {
        @Override // wd.k
        @Deprecated
        public final boolean apply(Character ch2) {
            return b(ch2.charValue());
        }
    }

    /* compiled from: CharMatcher.java */
    /* loaded from: classes2.dex */
    public static final class b extends a {

        /* renamed from: a, reason: collision with root package name */
        public final char f34163a;

        public b(char c10) {
            this.f34163a = c10;
        }

        @Override // wd.c
        public final boolean b(char c10) {
            if (c10 == this.f34163a) {
                return true;
            }
            return false;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("CharMatcher.is('");
            char[] cArr = {'\\', 'u', 0, 0, 0, 0};
            char c10 = this.f34163a;
            for (int i10 = 0; i10 < 4; i10++) {
                cArr[5 - i10] = "0123456789ABCDEF".charAt(c10 & 15);
                c10 = (char) (c10 >> 4);
            }
            sb2.append(String.copyValueOf(cArr));
            sb2.append("')");
            return sb2.toString();
        }
    }

    /* compiled from: CharMatcher.java */
    /* renamed from: wd.c$c, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC0498c extends a {

        /* renamed from: a, reason: collision with root package name */
        public final String f34164a;

        public AbstractC0498c(String str) {
            this.f34164a = str;
        }

        public final String toString() {
            return this.f34164a;
        }
    }

    /* compiled from: CharMatcher.java */
    /* loaded from: classes2.dex */
    public static final class d extends AbstractC0498c {

        /* renamed from: b, reason: collision with root package name */
        public static final d f34165b = new d();

        public d() {
            super("CharMatcher.none()");
        }

        @Override // wd.c
        public final int a(int i10, CharSequence charSequence) {
            aj.t.z(i10, charSequence.length());
            return -1;
        }

        @Override // wd.c
        public final boolean b(char c10) {
            return false;
        }
    }

    /* compiled from: CharMatcher.java */
    /* loaded from: classes2.dex */
    public static final class e extends AbstractC0498c {

        /* renamed from: b, reason: collision with root package name */
        public static final int f34166b = Integer.numberOfLeadingZeros(31);

        /* renamed from: c, reason: collision with root package name */
        public static final e f34167c = new e();

        public e() {
            super("CharMatcher.whitespace()");
        }

        @Override // wd.c
        public final boolean b(char c10) {
            if ("\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * c10) >>> f34166b) == c10) {
                return true;
            }
            return false;
        }
    }

    public int a(int i10, CharSequence charSequence) {
        int length = charSequence.length();
        aj.t.z(i10, length);
        while (i10 < length) {
            if (b(charSequence.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public abstract boolean b(char c10);
}
