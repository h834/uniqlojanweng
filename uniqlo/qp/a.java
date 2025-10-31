package qp;

/* compiled from: HttpUrl.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f28797a;

    /* renamed from: b, reason: collision with root package name */
    public final int f28798b;

    /* renamed from: c, reason: collision with root package name */
    public final String f28799c;

    /* compiled from: HttpUrl.java */
    /* renamed from: qp.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0392a {

        /* renamed from: a, reason: collision with root package name */
        public String f28800a;

        /* renamed from: b, reason: collision with root package name */
        public String f28801b;

        /* renamed from: c, reason: collision with root package name */
        public int f28802c = -1;

        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f28800a);
            sb2.append("://");
            int i10 = -1;
            if (this.f28801b.indexOf(58) != -1) {
                sb2.append('[');
                sb2.append(this.f28801b);
                sb2.append(']');
            } else {
                sb2.append(this.f28801b);
            }
            int i11 = this.f28802c;
            if (i11 == -1) {
                String str = this.f28800a;
                if (str.equals("http")) {
                    i11 = 80;
                } else if (str.equals("https")) {
                    i11 = 443;
                } else {
                    i11 = -1;
                }
            }
            String str2 = this.f28800a;
            if (str2.equals("http")) {
                i10 = 80;
            } else if (str2.equals("https")) {
                i10 = 443;
            }
            if (i11 != i10) {
                sb2.append(':');
                sb2.append(i11);
            }
            return sb2.toString();
        }
    }

    public a(C0392a c0392a) {
        String str = c0392a.f28800a;
        this.f28797a = c0392a.f28801b;
        int i10 = c0392a.f28802c;
        if (i10 == -1) {
            if (str.equals("http")) {
                i10 = 80;
            } else if (str.equals("https")) {
                i10 = 443;
            } else {
                i10 = -1;
            }
        }
        this.f28798b = i10;
        this.f28799c = c0392a.toString();
    }

    public static int a(char c10) {
        if (c10 >= '0' && c10 <= '9') {
            return c10 - '0';
        }
        char c11 = 'a';
        if (c10 < 'a' || c10 > 'f') {
            c11 = 'A';
            if (c10 < 'A' || c10 > 'F') {
                return -1;
            }
        }
        return (c10 - c11) + 10;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof a) && ((a) obj).f28799c.equals(this.f28799c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f28799c.hashCode();
    }

    public final String toString() {
        return this.f28799c;
    }
}
