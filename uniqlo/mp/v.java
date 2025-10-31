package mp;

import java.util.Arrays;
import wd.h;

/* compiled from: InternalChannelz.java */
/* loaded from: classes2.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final String f23597a;

    /* renamed from: b, reason: collision with root package name */
    public final a f23598b;

    /* renamed from: c, reason: collision with root package name */
    public final long f23599c;

    /* renamed from: d, reason: collision with root package name */
    public final x f23600d;

    /* renamed from: e, reason: collision with root package name */
    public final x f23601e;

    /* compiled from: InternalChannelz.java */
    /* loaded from: classes2.dex */
    public enum a {
        CT_UNKNOWN,
        CT_INFO,
        CT_WARNING,
        CT_ERROR
    }

    public v(String str, a aVar, long j10, x xVar) {
        this.f23597a = str;
        aj.t.t(aVar, "severity");
        this.f23598b = aVar;
        this.f23599c = j10;
        this.f23600d = null;
        this.f23601e = xVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        if (!a7.g.I(this.f23597a, vVar.f23597a) || !a7.g.I(this.f23598b, vVar.f23598b) || this.f23599c != vVar.f23599c || !a7.g.I(this.f23600d, vVar.f23600d) || !a7.g.I(this.f23601e, vVar.f23601e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f23597a, this.f23598b, Long.valueOf(this.f23599c), this.f23600d, this.f23601e});
    }

    public final String toString() {
        h.a c10 = wd.h.c(this);
        c10.b(this.f23597a, "description");
        c10.b(this.f23598b, "severity");
        c10.a(this.f23599c, "timestampNanos");
        c10.b(this.f23600d, "channelRef");
        c10.b(this.f23601e, "subchannelRef");
        return c10.toString();
    }
}
