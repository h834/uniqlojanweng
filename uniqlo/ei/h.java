package ei;

import yb.e0;

/* compiled from: X12Encoder.java */
/* loaded from: classes2.dex */
public final class h extends e0 {
    public h() {
        super(25);
    }

    @Override // yb.e0, ei.b
    public final void a(c cVar) {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            if (!cVar.c()) {
                break;
            }
            char b9 = cVar.b();
            cVar.f12974f++;
            b(b9, sb2);
            if (sb2.length() % 3 == 0) {
                e0.e(cVar, sb2);
                if (ac.g.v(cVar.f12969a, cVar.f12974f, 3) != 3) {
                    cVar.f12975g = 0;
                    break;
                }
            }
        }
        d(cVar, sb2);
    }

    @Override // yb.e0
    public final int b(char c10, StringBuilder sb2) {
        if (c10 != '\r') {
            if (c10 != ' ') {
                if (c10 != '*') {
                    if (c10 != '>') {
                        if (c10 >= '0' && c10 <= '9') {
                            sb2.append((char) ((c10 - '0') + 4));
                        } else if (c10 >= 'A' && c10 <= 'Z') {
                            sb2.append((char) ((c10 - 'A') + 14));
                        } else {
                            ac.g.r(c10);
                            throw null;
                        }
                    } else {
                        sb2.append((char) 2);
                    }
                } else {
                    sb2.append((char) 1);
                }
            } else {
                sb2.append((char) 3);
            }
        } else {
            sb2.append((char) 0);
        }
        return 1;
    }

    @Override // yb.e0
    public final int c() {
        return 3;
    }

    @Override // yb.e0
    public final void d(c cVar, StringBuilder sb2) {
        cVar.d(cVar.a());
        int a10 = cVar.h.f12983b - cVar.a();
        cVar.f12974f -= sb2.length();
        String str = cVar.f12969a;
        if ((str.length() - cVar.f12976i) - cVar.f12974f > 1 || a10 > 1 || (str.length() - cVar.f12976i) - cVar.f12974f != a10) {
            cVar.e((char) 254);
        }
        if (cVar.f12975g < 0) {
            cVar.f12975g = 0;
        }
    }
}
