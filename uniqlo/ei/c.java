package ei;

import java.nio.charset.StandardCharsets;

/* compiled from: EncoderContext.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f12969a;

    /* renamed from: b, reason: collision with root package name */
    public f f12970b;

    /* renamed from: c, reason: collision with root package name */
    public sh.c f12971c;

    /* renamed from: d, reason: collision with root package name */
    public sh.c f12972d;

    /* renamed from: e, reason: collision with root package name */
    public final StringBuilder f12973e;

    /* renamed from: f, reason: collision with root package name */
    public int f12974f;

    /* renamed from: g, reason: collision with root package name */
    public int f12975g;
    public e h;

    /* renamed from: i, reason: collision with root package name */
    public int f12976i;

    public c(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb2 = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i10 = 0; i10 < length; i10++) {
            char c10 = (char) (bytes[i10] & 255);
            if (c10 == '?' && str.charAt(i10) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb2.append(c10);
        }
        this.f12969a = sb2.toString();
        this.f12970b = f.FORCE_NONE;
        this.f12973e = new StringBuilder(str.length());
        this.f12975g = -1;
    }

    public final int a() {
        return this.f12973e.length();
    }

    public final char b() {
        return this.f12969a.charAt(this.f12974f);
    }

    public final boolean c() {
        if (this.f12974f < this.f12969a.length() - this.f12976i) {
            return true;
        }
        return false;
    }

    public final void d(int i10) {
        e eVar = this.h;
        if (eVar == null || i10 > eVar.f12983b) {
            this.h = e.f(i10, this.f12970b, this.f12971c, this.f12972d);
        }
    }

    public final void e(char c10) {
        this.f12973e.append(c10);
    }
}
