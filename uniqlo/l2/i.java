package l2;

import a2.p;
import d2.w;

/* compiled from: RangedUri.java */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final long f22099a;

    /* renamed from: b, reason: collision with root package name */
    public final long f22100b;

    /* renamed from: c, reason: collision with root package name */
    public final String f22101c;

    /* renamed from: d, reason: collision with root package name */
    public int f22102d;

    public i(long j10, long j11, String str) {
        this.f22101c = str == null ? "" : str;
        this.f22099a = j10;
        this.f22100b = j11;
    }

    public final i a(i iVar, String str) {
        long j10;
        long j11;
        long j12;
        String c10 = w.c(str, this.f22101c);
        if (iVar != null && c10.equals(w.c(str, iVar.f22101c))) {
            long j13 = this.f22100b;
            long j14 = iVar.f22100b;
            if (j13 != -1) {
                long j15 = this.f22099a;
                j10 = j13;
                if (j15 + j13 == iVar.f22099a) {
                    if (j14 == -1) {
                        j12 = -1;
                    } else {
                        j12 = j10 + j14;
                    }
                    return new i(j15, j12, c10);
                }
            } else {
                j10 = j13;
            }
            if (j14 != -1) {
                long j16 = iVar.f22099a;
                if (j16 + j14 == this.f22099a) {
                    if (j13 == -1) {
                        j11 = -1;
                    } else {
                        j11 = j14 + j10;
                    }
                    return new i(j16, j11, c10);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f22099a == iVar.f22099a && this.f22100b == iVar.f22100b && this.f22101c.equals(iVar.f22101c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (this.f22102d == 0) {
            this.f22102d = this.f22101c.hashCode() + ((((527 + ((int) this.f22099a)) * 31) + ((int) this.f22100b)) * 31);
        }
        return this.f22102d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RangedUri(referenceUri=");
        sb2.append(this.f22101c);
        sb2.append(", start=");
        sb2.append(this.f22099a);
        sb2.append(", length=");
        return p.j(sb2, this.f22100b, ")");
    }
}
