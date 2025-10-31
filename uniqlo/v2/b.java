package v2;

import androidx.media3.common.i;
import c4.f;
import java.util.List;
import u3.e;

/* compiled from: SubtitleDecoderFactory.java */
/* loaded from: classes.dex */
public interface b {

    /* renamed from: a, reason: collision with root package name */
    public static final a f32960a = new a();

    /* compiled from: SubtitleDecoderFactory.java */
    /* loaded from: classes.dex */
    public class a implements b {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public final e a(i iVar) {
            char c10;
            String str = iVar.f3973t;
            if (str != null) {
                switch (str.hashCode()) {
                    case -1351681404:
                        if (str.equals("application/dvbsubs")) {
                            c10 = 0;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -1248334819:
                        if (str.equals("application/pgs")) {
                            c10 = 1;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -1026075066:
                        if (str.equals("application/x-mp4-vtt")) {
                            c10 = 2;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -1004728940:
                        if (str.equals("text/vtt")) {
                            c10 = 3;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 691401887:
                        if (str.equals("application/x-quicktime-tx3g")) {
                            c10 = 4;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 822864842:
                        if (str.equals("text/x-ssa")) {
                            c10 = 5;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 930165504:
                        if (str.equals("application/x-mp4-cea-608")) {
                            c10 = 6;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1201784583:
                        if (str.equals("text/x-exoplayer-cues")) {
                            c10 = 7;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1566015601:
                        if (str.equals("application/cea-608")) {
                            c10 = '\b';
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1566016562:
                        if (str.equals("application/cea-708")) {
                            c10 = '\t';
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1668750253:
                        if (str.equals("application/x-subrip")) {
                            c10 = '\n';
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1693976202:
                        if (str.equals("application/ttml+xml")) {
                            c10 = 11;
                            break;
                        }
                        c10 = 65535;
                        break;
                    default:
                        c10 = 65535;
                        break;
                }
                int i10 = iVar.L;
                List<byte[]> list = iVar.f3974v;
                switch (c10) {
                    case 0:
                        return new w3.a(list);
                    case 1:
                        return new x3.a();
                    case 2:
                        return new c4.a();
                    case 3:
                        return new f();
                    case 4:
                        return new b4.a(list);
                    case 5:
                        return new y3.a(list);
                    case 6:
                    case '\b':
                        return new v3.a(str, i10);
                    case 7:
                        return new v2.a();
                    case '\t':
                        return new v3.b(i10, list);
                    case '\n':
                        return new z3.a();
                    case 11:
                        return new a4.c();
                }
            }
            throw new IllegalArgumentException(a0.a.k("Attempted to create decoder for unsupported MIME type: ", str));
        }

        public final boolean b(i iVar) {
            String str = iVar.f3973t;
            if (!"text/vtt".equals(str) && !"text/x-ssa".equals(str) && !"application/ttml+xml".equals(str) && !"application/x-mp4-vtt".equals(str) && !"application/x-subrip".equals(str) && !"application/x-quicktime-tx3g".equals(str) && !"application/cea-608".equals(str) && !"application/x-mp4-cea-608".equals(str) && !"application/cea-708".equals(str) && !"application/dvbsubs".equals(str) && !"application/pgs".equals(str) && !"text/x-exoplayer-cues".equals(str)) {
                return false;
            }
            return true;
        }
    }
}
