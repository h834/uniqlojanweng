package c4;

import androidx.media3.extractor.text.SubtitleDecoderException;
import c2.a;
import c4.e;
import d2.q;
import d2.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;

/* compiled from: Mp4WebvttDecoder.java */
/* loaded from: classes.dex */
public final class a extends u3.c {

    /* renamed from: m, reason: collision with root package name */
    public final q f7087m = new q();

    @Override // u3.c
    public final u3.d h(byte[] bArr, int i10, boolean z10) {
        c2.a a10;
        q qVar = this.f7087m;
        qVar.E(bArr, i10);
        ArrayList arrayList = new ArrayList();
        while (true) {
            int i11 = qVar.f11345c - qVar.f11344b;
            if (i11 > 0) {
                if (i11 >= 8) {
                    int f10 = qVar.f();
                    if (qVar.f() == 1987343459) {
                        int i12 = f10 - 8;
                        CharSequence charSequence = null;
                        a.C0081a c0081a = null;
                        while (i12 > 0) {
                            if (i12 >= 8) {
                                int f11 = qVar.f();
                                int f12 = qVar.f();
                                int i13 = f11 - 8;
                                byte[] bArr2 = qVar.f11343a;
                                int i14 = qVar.f11344b;
                                int i15 = y.f11361a;
                                String str = new String(bArr2, i14, i13, wd.d.f34170c);
                                qVar.H(i13);
                                i12 = (i12 - 8) - i13;
                                if (f12 == 1937011815) {
                                    e.d dVar = new e.d();
                                    e.e(str, dVar);
                                    c0081a = dVar.a();
                                } else if (f12 == 1885436268) {
                                    charSequence = e.f(null, str.trim(), Collections.emptyList());
                                }
                            } else {
                                throw new SubtitleDecoderException("Incomplete vtt cue box header found.");
                            }
                        }
                        if (charSequence == null) {
                            charSequence = "";
                        }
                        if (c0081a != null) {
                            c0081a.f7043a = charSequence;
                            a10 = c0081a.a();
                        } else {
                            Pattern pattern = e.f7111a;
                            e.d dVar2 = new e.d();
                            dVar2.f7126c = charSequence;
                            a10 = dVar2.a().a();
                        }
                        arrayList.add(a10);
                    } else {
                        qVar.H(f10 - 8);
                    }
                } else {
                    throw new SubtitleDecoderException("Incomplete Mp4Webvtt Top Level box header found.");
                }
            } else {
                return new x3.b(1, arrayList);
            }
        }
    }
}
