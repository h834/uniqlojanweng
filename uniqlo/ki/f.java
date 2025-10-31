package ki;

import com.google.zxing.NotFoundException;

/* compiled from: AI013x0xDecoder.java */
/* loaded from: classes2.dex */
public abstract class f extends i {
    public f(zh.a aVar) {
        super(aVar);
    }

    @Override // ki.j
    public final String a() {
        if (this.f20853a.f38383b == 60) {
            StringBuilder sb2 = new StringBuilder();
            b(5, sb2);
            f(sb2, 45, 15);
            return sb2.toString();
        }
        throw NotFoundException.f10502c;
    }
}
