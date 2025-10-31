package n1;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import androidx.annotation.NonNull;
import java.util.stream.IntStream;

/* compiled from: UnprecomputeTextOnModificationSpannable.java */
/* loaded from: classes.dex */
public final class k implements Spannable {

    /* renamed from: a, reason: collision with root package name */
    public boolean f23838a = false;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public Spannable f23839b;

    public k(@NonNull Spannable spannable) {
        this.f23839b = spannable;
    }

    public final void a() {
        boolean z10;
        Spannable spannable = this.f23839b;
        if (!this.f23838a) {
            if (!(spannable instanceof PrecomputedText) && !(spannable instanceof t0.d)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                this.f23839b = new SpannableString(spannable);
            }
        }
        this.f23838a = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i10) {
        return this.f23839b.charAt(i10);
    }

    @Override // java.lang.CharSequence
    @NonNull
    public final IntStream chars() {
        return this.f23839b.chars();
    }

    @Override // java.lang.CharSequence
    @NonNull
    public final IntStream codePoints() {
        return this.f23839b.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f23839b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f23839b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f23839b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        return (T[]) this.f23839b.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f23839b.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f23839b.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        a();
        this.f23839b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i10, int i11, int i12) {
        a();
        this.f23839b.setSpan(obj, i10, i11, i12);
    }

    @Override // java.lang.CharSequence
    @NonNull
    public final CharSequence subSequence(int i10, int i11) {
        return this.f23839b.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    @NonNull
    public final String toString() {
        return this.f23839b.toString();
    }

    public k(@NonNull CharSequence charSequence) {
        this.f23839b = new SpannableString(charSequence);
    }
}
