package ki;

import com.google.zxing.NotFoundException;

/* compiled from: AI013x0x1xDecoder.java */
/* loaded from: classes2.dex */
public final class e extends i {

    /* renamed from: c, reason: collision with root package name */
    public final String f20851c;

    /* renamed from: d, reason: collision with root package name */
    public final String f20852d;

    public e(zh.a aVar, String str, String str2) {
        super(aVar);
        this.f20851c = str2;
        this.f20852d = str;
    }

    @Override // ki.j
    public final String a() {
        if (this.f20853a.f38383b == 84) {
            StringBuilder sb2 = new StringBuilder();
            b(8, sb2);
            f(sb2, 48, 20);
            int d5 = this.f20854b.d(68, 16);
            if (d5 != 38400) {
                sb2.append('(');
                sb2.append(this.f20851c);
                sb2.append(')');
                int i10 = d5 % 32;
                int i11 = d5 / 32;
                int i12 = (i11 % 12) + 1;
                int i13 = i11 / 12;
                if (i13 / 10 == 0) {
                    sb2.append('0');
                }
                sb2.append(i13);
                if (i12 / 10 == 0) {
                    sb2.append('0');
                }
                sb2.append(i12);
                if (i10 / 10 == 0) {
                    sb2.append('0');
                }
                sb2.append(i10);
            }
            return sb2.toString();
        }
        throw NotFoundException.f10502c;
    }

    @Override // ki.i
    public final void d(int i10, StringBuilder sb2) {
        sb2.append('(');
        sb2.append(this.f20852d);
        sb2.append(i10 / 100000);
        sb2.append(')');
    }

    @Override // ki.i
    public final int e(int i10) {
        return i10 % 100000;
    }
}
