package n2;

import android.text.TextUtils;
import androidx.media3.common.ParserException;
import androidx.media3.common.i;
import b3.c0;
import b3.d0;
import b3.f0;
import d2.v;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: WebvttExtractor.java */
/* loaded from: classes.dex */
public final class q implements b3.n {

    /* renamed from: g, reason: collision with root package name */
    public static final Pattern f23957g = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern h = Pattern.compile("MPEGTS:(-?\\d+)");

    /* renamed from: a, reason: collision with root package name */
    public final String f23958a;

    /* renamed from: b, reason: collision with root package name */
    public final v f23959b;

    /* renamed from: d, reason: collision with root package name */
    public b3.p f23961d;

    /* renamed from: f, reason: collision with root package name */
    public int f23963f;

    /* renamed from: c, reason: collision with root package name */
    public final d2.q f23960c = new d2.q();

    /* renamed from: e, reason: collision with root package name */
    public byte[] f23962e = new byte[1024];

    public q(String str, v vVar) {
        this.f23958a = str;
        this.f23959b = vVar;
    }

    public final f0 b(long j10) {
        f0 t7 = this.f23961d.t(0, 3);
        i.a aVar = new i.a();
        aVar.f3988k = "text/vtt";
        aVar.f3981c = this.f23958a;
        aVar.f3992o = j10;
        t7.c(aVar.a());
        this.f23961d.o();
        return t7;
    }

    @Override // b3.n
    public final void c(b3.p pVar) {
        this.f23961d = pVar;
        pVar.l(new d0.b(-9223372036854775807L));
    }

    @Override // b3.n
    public final void f(long j10, long j11) {
        throw new IllegalStateException();
    }

    @Override // b3.n
    public final boolean g(b3.o oVar) {
        b3.i iVar = (b3.i) oVar;
        iVar.d(this.f23962e, 0, 6, false);
        byte[] bArr = this.f23962e;
        d2.q qVar = this.f23960c;
        qVar.E(bArr, 6);
        if (c4.g.a(qVar)) {
            return true;
        }
        iVar.d(this.f23962e, 6, 3, false);
        qVar.E(this.f23962e, 9);
        return c4.g.a(qVar);
    }

    @Override // b3.n
    public final int h(b3.o oVar, c0 c0Var) {
        String g4;
        int length;
        this.f23961d.getClass();
        int length2 = (int) oVar.getLength();
        int i10 = this.f23963f;
        byte[] bArr = this.f23962e;
        if (i10 == bArr.length) {
            if (length2 != -1) {
                length = length2;
            } else {
                length = bArr.length;
            }
            this.f23962e = Arrays.copyOf(bArr, (length * 3) / 2);
        }
        byte[] bArr2 = this.f23962e;
        int i11 = this.f23963f;
        int read = oVar.read(bArr2, i11, bArr2.length - i11);
        if (read != -1) {
            int i12 = this.f23963f + read;
            this.f23963f = i12;
            if (length2 == -1 || i12 != length2) {
                return 0;
            }
        }
        d2.q qVar = new d2.q(this.f23962e);
        c4.g.d(qVar);
        String g10 = qVar.g();
        long j10 = 0;
        long j11 = 0;
        while (true) {
            Matcher matcher = null;
            if (!TextUtils.isEmpty(g10)) {
                if (g10.startsWith("X-TIMESTAMP-MAP")) {
                    Matcher matcher2 = f23957g.matcher(g10);
                    if (matcher2.find()) {
                        Matcher matcher3 = h.matcher(g10);
                        if (matcher3.find()) {
                            String group = matcher2.group(1);
                            group.getClass();
                            j11 = c4.g.c(group);
                            String group2 = matcher3.group(1);
                            group2.getClass();
                            j10 = (Long.parseLong(group2) * 1000000) / 90000;
                        } else {
                            throw ParserException.a("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(g10), null);
                        }
                    } else {
                        throw ParserException.a("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(g10), null);
                    }
                }
                g10 = qVar.g();
            } else {
                while (true) {
                    String g11 = qVar.g();
                    if (g11 == null) {
                        break;
                    }
                    if (c4.g.f7136a.matcher(g11).matches()) {
                        do {
                            g4 = qVar.g();
                            if (g4 != null) {
                            }
                        } while (!g4.isEmpty());
                    } else {
                        Matcher matcher4 = c4.e.f7111a.matcher(g11);
                        if (matcher4.matches()) {
                            matcher = matcher4;
                            break;
                        }
                    }
                }
                if (matcher == null) {
                    b(0L);
                    return -1;
                }
                String group3 = matcher.group(1);
                group3.getClass();
                long c10 = c4.g.c(group3);
                long b9 = this.f23959b.b(((((j10 + c10) - j11) * 90000) / 1000000) % 8589934592L);
                f0 b10 = b(b9 - c10);
                byte[] bArr3 = this.f23962e;
                int i13 = this.f23963f;
                d2.q qVar2 = this.f23960c;
                qVar2.E(bArr3, i13);
                b10.a(this.f23963f, qVar2);
                b10.b(b9, 1, this.f23963f, 0, null);
                return -1;
            }
        }
    }

    @Override // b3.n
    public final void a() {
    }
}
