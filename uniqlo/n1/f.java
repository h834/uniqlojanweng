package n1;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import androidx.annotation.NonNull;

/* compiled from: EmojiSpan.java */
/* loaded from: classes.dex */
public abstract class f extends ReplacementSpan {

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final e f23829b;

    /* renamed from: a, reason: collision with root package name */
    public final Paint.FontMetricsInt f23828a = new Paint.FontMetricsInt();

    /* renamed from: c, reason: collision with root package name */
    public float f23830c = 1.0f;

    public f(@NonNull e eVar) {
        if (eVar != null) {
            this.f23829b = eVar;
            return;
        }
        throw new NullPointerException("metadata cannot be null");
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(@NonNull Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        short s10;
        Paint.FontMetricsInt fontMetricsInt2 = this.f23828a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float abs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        e eVar = this.f23829b;
        o1.a c10 = eVar.c();
        int a10 = c10.a(14);
        short s11 = 0;
        if (a10 != 0) {
            s10 = c10.f25536b.getShort(a10 + c10.f25535a);
        } else {
            s10 = 0;
        }
        this.f23830c = abs / s10;
        o1.a c11 = eVar.c();
        int a11 = c11.a(14);
        if (a11 != 0) {
            c11.f25536b.getShort(a11 + c11.f25535a);
        }
        o1.a c12 = eVar.c();
        int a12 = c12.a(12);
        if (a12 != 0) {
            s11 = c12.f25536b.getShort(a12 + c12.f25535a);
        }
        short s12 = (short) (s11 * this.f23830c);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s12;
    }
}
