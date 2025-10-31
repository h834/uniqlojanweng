package ki;

import com.google.zxing.NotFoundException;
import yb.w5;

/* compiled from: AI01393xDecoder.java */
/* loaded from: classes2.dex */
public final class d extends h {
    public d(zh.a aVar) {
        super(aVar);
    }

    @Override // ki.j
    public final String a() {
        if (this.f20853a.f38383b >= 48) {
            StringBuilder sb2 = new StringBuilder();
            b(8, sb2);
            w5 w5Var = this.f20854b;
            int d5 = w5Var.d(48, 2);
            sb2.append("(393");
            sb2.append(d5);
            sb2.append(')');
            int d10 = w5Var.d(50, 10);
            if (d10 / 100 == 0) {
                sb2.append('0');
            }
            if (d10 / 10 == 0) {
                sb2.append('0');
            }
            sb2.append(d10);
            sb2.append(w5Var.b(60, null).f20860b);
            return sb2.toString();
        }
        throw NotFoundException.f10502c;
    }
}
