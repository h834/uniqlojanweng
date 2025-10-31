package xc;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.google.android.gms.common.api.a;

/* compiled from: StaticLayoutBuilderCompat.java */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public CharSequence f35301a;

    /* renamed from: b, reason: collision with root package name */
    public final TextPaint f35302b;

    /* renamed from: c, reason: collision with root package name */
    public final int f35303c;

    /* renamed from: d, reason: collision with root package name */
    public int f35304d;

    /* renamed from: k, reason: collision with root package name */
    public boolean f35310k;

    /* renamed from: e, reason: collision with root package name */
    public Layout.Alignment f35305e = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: f, reason: collision with root package name */
    public int f35306f = a.e.API_PRIORITY_OTHER;

    /* renamed from: g, reason: collision with root package name */
    public float f35307g = 0.0f;
    public float h = 1.0f;

    /* renamed from: i, reason: collision with root package name */
    public int f35308i = 1;

    /* renamed from: j, reason: collision with root package name */
    public boolean f35309j = true;

    /* renamed from: l, reason: collision with root package name */
    public TextUtils.TruncateAt f35311l = null;

    /* compiled from: StaticLayoutBuilderCompat.java */
    /* loaded from: classes2.dex */
    public static class a extends Exception {
    }

    public h(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.f35301a = charSequence;
        this.f35302b = textPaint;
        this.f35303c = i10;
        this.f35304d = charSequence.length();
    }

    public final StaticLayout a() {
        TextDirectionHeuristic textDirectionHeuristic;
        if (this.f35301a == null) {
            this.f35301a = "";
        }
        int max = Math.max(0, this.f35303c);
        CharSequence charSequence = this.f35301a;
        int i10 = this.f35306f;
        TextPaint textPaint = this.f35302b;
        if (i10 == 1) {
            charSequence = TextUtils.ellipsize(charSequence, textPaint, max, this.f35311l);
        }
        int min = Math.min(charSequence.length(), this.f35304d);
        this.f35304d = min;
        if (this.f35310k && this.f35306f == 1) {
            this.f35305e = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, 0, min, textPaint, max);
        obtain.setAlignment(this.f35305e);
        obtain.setIncludePad(this.f35309j);
        if (this.f35310k) {
            textDirectionHeuristic = TextDirectionHeuristics.RTL;
        } else {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        }
        obtain.setTextDirection(textDirectionHeuristic);
        TextUtils.TruncateAt truncateAt = this.f35311l;
        if (truncateAt != null) {
            obtain.setEllipsize(truncateAt);
        }
        obtain.setMaxLines(this.f35306f);
        float f10 = this.f35307g;
        if (f10 != 0.0f || this.h != 1.0f) {
            obtain.setLineSpacing(f10, this.h);
        }
        if (this.f35306f > 1) {
            obtain.setHyphenationFrequency(this.f35308i);
        }
        return obtain.build();
    }
}
