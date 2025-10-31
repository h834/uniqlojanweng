package androidx.media3.extractor.flv;

import androidx.media3.common.i;
import androidx.media3.extractor.flv.TagPayloadReader;
import b3.a;
import b3.f0;
import d2.p;
import d2.q;
import java.util.Collections;

/* compiled from: AudioTagPayloadReader.java */
/* loaded from: classes.dex */
public final class a extends TagPayloadReader {

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f5237e = {5512, 11025, 22050, 44100};

    /* renamed from: b, reason: collision with root package name */
    public boolean f5238b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f5239c;

    /* renamed from: d, reason: collision with root package name */
    public int f5240d;

    public a(f0 f0Var) {
        super(f0Var);
    }

    public final boolean a(q qVar) {
        String str;
        if (!this.f5238b) {
            int v4 = qVar.v();
            int i10 = (v4 >> 4) & 15;
            this.f5240d = i10;
            f0 f0Var = this.f5236a;
            if (i10 == 2) {
                int i11 = f5237e[(v4 >> 2) & 3];
                i.a aVar = new i.a();
                aVar.f3988k = "audio/mpeg";
                aVar.f4000x = 1;
                aVar.f4001y = i11;
                f0Var.c(aVar.a());
                this.f5239c = true;
            } else if (i10 != 7 && i10 != 8) {
                if (i10 != 10) {
                    throw new TagPayloadReader.UnsupportedFormatException("Audio format not supported: " + this.f5240d);
                }
            } else {
                if (i10 == 7) {
                    str = "audio/g711-alaw";
                } else {
                    str = "audio/g711-mlaw";
                }
                i.a aVar2 = new i.a();
                aVar2.f3988k = str;
                aVar2.f4000x = 1;
                aVar2.f4001y = 8000;
                f0Var.c(aVar2.a());
                this.f5239c = true;
            }
            this.f5238b = true;
        } else {
            qVar.H(1);
        }
        return true;
    }

    public final boolean b(long j10, q qVar) {
        int i10 = this.f5240d;
        f0 f0Var = this.f5236a;
        if (i10 == 2) {
            int i11 = qVar.f11345c - qVar.f11344b;
            f0Var.a(i11, qVar);
            this.f5236a.b(j10, 1, i11, 0, null);
            return true;
        }
        int v4 = qVar.v();
        if (v4 == 0 && !this.f5239c) {
            int i12 = qVar.f11345c - qVar.f11344b;
            byte[] bArr = new byte[i12];
            qVar.d(bArr, 0, i12);
            a.C0070a c10 = b3.a.c(new p(bArr, i12), false);
            i.a aVar = new i.a();
            aVar.f3988k = "audio/mp4a-latm";
            aVar.h = c10.f6389c;
            aVar.f4000x = c10.f6388b;
            aVar.f4001y = c10.f6387a;
            aVar.f3990m = Collections.singletonList(bArr);
            f0Var.c(new i(aVar));
            this.f5239c = true;
            return false;
        }
        if (this.f5240d == 10 && v4 != 1) {
            return false;
        }
        int i13 = qVar.f11345c - qVar.f11344b;
        f0Var.a(i13, qVar);
        this.f5236a.b(j10, 1, i13, 0, null);
        return true;
    }
}
