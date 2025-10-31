package androidx.emoji2.text;

import android.text.TextPaint;
import androidx.emoji2.text.d;

/* compiled from: DefaultGlyphChecker.java */
/* loaded from: classes.dex */
public final class b implements d.InterfaceC0031d {

    /* renamed from: b, reason: collision with root package name */
    public static final ThreadLocal<StringBuilder> f3247b = new ThreadLocal<>();

    /* renamed from: a, reason: collision with root package name */
    public final TextPaint f3248a;

    public b() {
        TextPaint textPaint = new TextPaint();
        this.f3248a = textPaint;
        textPaint.setTextSize(10.0f);
    }
}
