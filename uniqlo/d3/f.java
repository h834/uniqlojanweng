package d3;

import androidx.media3.common.i;
import d2.k;
import d2.q;
import d2.y;
import xd.n0;
import xd.t;

/* compiled from: ListChunk.java */
/* loaded from: classes.dex */
public final class f implements a {

    /* renamed from: a, reason: collision with root package name */
    public final t<a> f11411a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11412b;

    public f(int i10, n0 n0Var) {
        this.f11412b = i10;
        this.f11411a = n0Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x0036. Please report as an issue. */
    public static f c(int i10, q qVar) {
        a aVar;
        String str;
        String str2;
        a gVar;
        t.a aVar2 = new t.a();
        int i11 = qVar.f11345c;
        int i12 = -2;
        while (qVar.f11345c - qVar.f11344b > 8) {
            int i13 = qVar.i();
            int i14 = qVar.f11344b + qVar.i();
            qVar.F(i14);
            if (i13 == 1414744396) {
                aVar = c(qVar.i(), qVar);
            } else {
                switch (i13) {
                    case 1718776947:
                        if (i12 == 2) {
                            qVar.H(4);
                            int i15 = qVar.i();
                            int i16 = qVar.i();
                            qVar.H(4);
                            int i17 = qVar.i();
                            switch (i17) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str2 = "video/mp4v-es";
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str2 = "video/avc";
                                    break;
                                case 842289229:
                                    str2 = "video/mp42";
                                    break;
                                case 859066445:
                                    str2 = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str2 = "video/mjpeg";
                                    break;
                                default:
                                    str2 = null;
                                    break;
                            }
                            if (str2 == null) {
                                androidx.activity.b.n("Ignoring track with unsupported compression ", i17, "StreamFormatChunk");
                            } else {
                                i.a aVar3 = new i.a();
                                aVar3.f3993p = i15;
                                aVar3.f3994q = i16;
                                aVar3.f3988k = str2;
                                gVar = new g(new i(aVar3));
                                aVar = gVar;
                                break;
                            }
                        } else if (i12 == 1) {
                            int n10 = qVar.n();
                            if (n10 == 1) {
                                str = "audio/raw";
                            } else if (n10 != 85) {
                                if (n10 == 255) {
                                    str = "audio/mp4a-latm";
                                } else if (n10 != 8192) {
                                    if (n10 != 8193) {
                                        str = null;
                                    } else {
                                        str = "audio/vnd.dts";
                                    }
                                } else {
                                    str = "audio/ac3";
                                }
                            } else {
                                str = "audio/mpeg";
                            }
                            if (str == null) {
                                androidx.activity.b.n("Ignoring track with unsupported format tag ", n10, "StreamFormatChunk");
                            } else {
                                int n11 = qVar.n();
                                int i18 = qVar.i();
                                qVar.H(6);
                                int v4 = y.v(qVar.A());
                                int n12 = qVar.n();
                                byte[] bArr = new byte[n12];
                                qVar.d(bArr, 0, n12);
                                i.a aVar4 = new i.a();
                                aVar4.f3988k = str;
                                aVar4.f4000x = n11;
                                aVar4.f4001y = i18;
                                if ("audio/raw".equals(str) && v4 != 0) {
                                    aVar4.f4002z = v4;
                                }
                                if ("audio/mp4a-latm".equals(str) && n12 > 0) {
                                    aVar4.f3990m = t.w(bArr);
                                }
                                aVar = new g(new i(aVar4));
                                break;
                            }
                        } else {
                            k.f("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + y.B(i12));
                        }
                        aVar = null;
                        break;
                    case 1751742049:
                        int i19 = qVar.i();
                        qVar.H(8);
                        int i20 = qVar.i();
                        int i21 = qVar.i();
                        qVar.H(4);
                        qVar.i();
                        qVar.H(12);
                        aVar = new c(i19, i20, i21);
                        break;
                    case 1752331379:
                        int i22 = qVar.i();
                        qVar.H(12);
                        qVar.i();
                        int i23 = qVar.i();
                        int i24 = qVar.i();
                        qVar.H(4);
                        int i25 = qVar.i();
                        int i26 = qVar.i();
                        qVar.H(8);
                        gVar = new d(i22, i23, i24, i25, i26);
                        aVar = gVar;
                        break;
                    case 1852994675:
                        aVar = new h(qVar.s(qVar.f11345c - qVar.f11344b));
                        break;
                    default:
                        aVar = null;
                        break;
                }
            }
            if (aVar != null) {
                if (aVar.a() == 1752331379) {
                    int i27 = ((d) aVar).f11395a;
                    if (i27 != 1935960438) {
                        if (i27 != 1935963489) {
                            if (i27 != 1937012852) {
                                k.f("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(i27));
                                i12 = -1;
                            } else {
                                i12 = 3;
                            }
                        } else {
                            i12 = 1;
                        }
                    } else {
                        i12 = 2;
                    }
                }
                aVar2.b(aVar);
            }
            qVar.G(i14);
            qVar.F(i11);
        }
        return new f(i10, aVar2.e());
    }

    @Override // d3.a
    public final int a() {
        return this.f11412b;
    }

    public final <T extends a> T b(Class<T> cls) {
        t.b listIterator = this.f11411a.listIterator(0);
        while (listIterator.hasNext()) {
            T t7 = (T) listIterator.next();
            if (t7.getClass() == cls) {
                return t7;
            }
        }
        return null;
    }
}
