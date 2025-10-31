package yb;

import com.google.android.gms.internal.measurement.zzng;
import com.google.android.gms.internal.measurement.zzns;
import com.google.android.gms.internal.measurement.zznx;
import com.google.android.gms.internal.measurement.zzny;
import com.google.android.gms.internal.measurement.zzoe;
import com.google.android.gms.internal.measurement.zzop;
import com.google.android.gms.internal.measurement.zzpn;
import com.google.android.gms.internal.measurement.zzpt;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public /* synthetic */ class e0 implements j0, ei.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36909a;

    public static void e(ei.c cVar, StringBuilder sb2) {
        int charAt = sb2.charAt(2) + (sb2.charAt(1) * '(') + (sb2.charAt(0) * 1600) + 1;
        cVar.f12973e.append(new String(new char[]{(char) (charAt / 256), (char) (charAt % 256)}));
        sb2.delete(0, 3);
    }

    public void a(ei.c cVar) {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            if (!cVar.c()) {
                break;
            }
            char b9 = cVar.b();
            cVar.f12974f++;
            int b10 = b(b9, sb2);
            int a10 = cVar.a() + ((sb2.length() / 3) << 1);
            cVar.d(a10);
            int i10 = cVar.h.f12983b - a10;
            if (!cVar.c()) {
                StringBuilder sb3 = new StringBuilder();
                if (sb2.length() % 3 == 2 && i10 != 2) {
                    int length = sb2.length();
                    sb2.delete(length - b10, length);
                    cVar.f12974f--;
                    b10 = b(cVar.b(), sb3);
                    cVar.h = null;
                }
                while (sb2.length() % 3 == 1 && (b10 > 3 || i10 != 1)) {
                    int length2 = sb2.length();
                    sb2.delete(length2 - b10, length2);
                    cVar.f12974f--;
                    b10 = b(cVar.b(), sb3);
                    cVar.h = null;
                }
            } else if (sb2.length() % 3 == 0) {
                if (ac.g.v(cVar.f12969a, cVar.f12974f, c()) != c()) {
                    cVar.f12975g = 0;
                    break;
                }
            }
        }
        d(cVar, sb2);
    }

    public int b(char c10, StringBuilder sb2) {
        if (c10 == ' ') {
            sb2.append((char) 3);
            return 1;
        }
        if (c10 >= '0' && c10 <= '9') {
            sb2.append((char) ((c10 - '0') + 4));
            return 1;
        }
        if (c10 >= 'A' && c10 <= 'Z') {
            sb2.append((char) ((c10 - 'A') + 14));
            return 1;
        }
        if (c10 < ' ') {
            sb2.append((char) 0);
            sb2.append(c10);
            return 2;
        }
        if (c10 <= '/') {
            sb2.append((char) 1);
            sb2.append((char) (c10 - '!'));
            return 2;
        }
        if (c10 <= '@') {
            sb2.append((char) 1);
            sb2.append((char) ((c10 - ':') + 15));
            return 2;
        }
        if (c10 <= '_') {
            sb2.append((char) 1);
            sb2.append((char) ((c10 - '[') + 22));
            return 2;
        }
        if (c10 <= 127) {
            sb2.append((char) 2);
            sb2.append((char) (c10 - '`'));
            return 2;
        }
        sb2.append("\u0001\u001e");
        return b((char) (c10 - 128), sb2) + 2;
    }

    public int c() {
        return 1;
    }

    public void d(ei.c cVar, StringBuilder sb2) {
        int length = (sb2.length() / 3) << 1;
        int length2 = sb2.length() % 3;
        int a10 = cVar.a() + length;
        cVar.d(a10);
        int i10 = cVar.h.f12983b - a10;
        if (length2 == 2) {
            sb2.append((char) 0);
            while (sb2.length() >= 3) {
                e(cVar, sb2);
            }
            if (cVar.c()) {
                cVar.e((char) 254);
            }
        } else if (i10 == 1 && length2 == 1) {
            while (sb2.length() >= 3) {
                e(cVar, sb2);
            }
            if (cVar.c()) {
                cVar.e((char) 254);
            }
            cVar.f12974f--;
        } else if (length2 == 0) {
            while (sb2.length() >= 3) {
                e(cVar, sb2);
            }
            if (i10 > 0 || cVar.c()) {
                cVar.e((char) 254);
            }
        } else {
            throw new IllegalStateException("Unexpected case. Please report!");
        }
        cVar.f12975g = 0;
    }

    @Override // yb.j0
    public final Object zza() {
        switch (this.f36909a) {
            case 0:
                return Boolean.valueOf(zzns.zza());
            case 1:
                return Boolean.valueOf(zzpn.zzb());
            case 2:
                return Boolean.valueOf(zzpt.zza());
            case 3:
                return Boolean.valueOf(zznx.zza());
            case 4:
                return Integer.valueOf((int) zzng.zzaj());
            case 5:
                return Boolean.valueOf(zzop.zza());
            case 6:
                return Integer.valueOf((int) zzng.zzah());
            case 7:
                return Integer.valueOf((int) zzng.zzam());
            case 8:
                return Long.valueOf(zzng.zzb());
            case 9:
                return Long.valueOf(zzng.zzs());
            case 10:
                return Long.valueOf(zzng.zzv());
            case 11:
                return Long.valueOf(zzng.zzg());
            case 12:
                return Long.valueOf(zzng.zzw());
            case 13:
                return Long.valueOf(zzng.zzd());
            case 14:
                return Integer.valueOf((int) zzng.zzj());
            case 15:
                return Long.valueOf(zzng.zzaa());
            case 16:
                return zzng.zzay();
            case 17:
                return zzng.zzbc();
            case 18:
                return zzng.zzar();
            case 19:
                return Boolean.valueOf(zzoe.zzd());
            case 20:
                return Boolean.valueOf(zzny.zzc());
            case 21:
                return Boolean.valueOf(zzns.zzb());
            default:
                return Integer.valueOf((int) zzng.zzan());
        }
    }
}
