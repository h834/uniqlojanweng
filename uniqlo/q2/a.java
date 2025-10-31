package q2;

import androidx.fragment.app.x;
import androidx.media3.common.i;
import m3.g;

/* compiled from: MetadataDecoderFactory.java */
/* loaded from: classes.dex */
public interface a {

    /* renamed from: a, reason: collision with root package name */
    public static final C0378a f28015a = new C0378a();

    /* compiled from: MetadataDecoderFactory.java */
    /* renamed from: q2.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0378a implements a {
        @Override // q2.a
        public final x a(i iVar) {
            String str = iVar.f3973t;
            if (str != null) {
                str.hashCode();
                char c10 = 65535;
                switch (str.hashCode()) {
                    case -1354451219:
                        if (str.equals("application/vnd.dvb.ait")) {
                            c10 = 0;
                            break;
                        }
                        break;
                    case -1348231605:
                        if (str.equals("application/x-icy")) {
                            c10 = 1;
                            break;
                        }
                        break;
                    case -1248341703:
                        if (str.equals("application/id3")) {
                            c10 = 2;
                            break;
                        }
                        break;
                    case 1154383568:
                        if (str.equals("application/x-emsg")) {
                            c10 = 3;
                            break;
                        }
                        break;
                    case 1652648887:
                        if (str.equals("application/x-scte35")) {
                            c10 = 4;
                            break;
                        }
                        break;
                }
                switch (c10) {
                    case 0:
                        return new i3.b();
                    case 1:
                        return new l3.a();
                    case 2:
                        return new g(null);
                    case 3:
                        return new j3.b();
                    case 4:
                        return new o3.c();
                }
            }
            throw new IllegalArgumentException(a0.a.k("Attempted to create decoder for unsupported MIME type: ", str));
        }

        @Override // q2.a
        public final boolean e(i iVar) {
            String str = iVar.f3973t;
            if (!"application/id3".equals(str) && !"application/x-emsg".equals(str) && !"application/x-scte35".equals(str) && !"application/x-icy".equals(str) && !"application/vnd.dvb.ait".equals(str)) {
                return false;
            }
            return true;
        }
    }

    x a(i iVar);

    boolean e(i iVar);
}
