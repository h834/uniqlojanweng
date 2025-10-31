package xc;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* compiled from: TextDrawableHelper.java */
/* loaded from: classes2.dex */
public final class i {

    /* renamed from: c, reason: collision with root package name */
    public float f35314c;

    /* renamed from: d, reason: collision with root package name */
    public float f35315d;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference<b> f35317f;

    /* renamed from: g, reason: collision with root package name */
    public bd.d f35318g;

    /* renamed from: a, reason: collision with root package name */
    public final TextPaint f35312a = new TextPaint(1);

    /* renamed from: b, reason: collision with root package name */
    public final a f35313b = new a();

    /* renamed from: e, reason: collision with root package name */
    public boolean f35316e = true;

    /* compiled from: TextDrawableHelper.java */
    /* loaded from: classes2.dex */
    public class a extends androidx.datastore.preferences.protobuf.f {
        public a() {
        }

        @Override // androidx.datastore.preferences.protobuf.f
        public final void k(int i10) {
            i iVar = i.this;
            iVar.f35316e = true;
            b bVar = iVar.f35317f.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.f
        public final void o(@NonNull Typeface typeface, boolean z10) {
            if (z10) {
                return;
            }
            i iVar = i.this;
            iVar.f35316e = true;
            b bVar = iVar.f35317f.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    /* compiled from: TextDrawableHelper.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a();

        @NonNull
        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public i(b bVar) {
        this.f35317f = new WeakReference<>(null);
        this.f35317f = new WeakReference<>(bVar);
    }

    public final void a(String str) {
        float measureText;
        float f10 = 0.0f;
        TextPaint textPaint = this.f35312a;
        if (str == null) {
            measureText = 0.0f;
        } else {
            measureText = textPaint.measureText((CharSequence) str, 0, str.length());
        }
        this.f35314c = measureText;
        if (str != null) {
            f10 = Math.abs(textPaint.getFontMetrics().ascent);
        }
        this.f35315d = f10;
        this.f35316e = false;
    }

    public final void b(bd.d dVar, Context context) {
        if (this.f35318g != dVar) {
            this.f35318g = dVar;
            if (dVar != null) {
                TextPaint textPaint = this.f35312a;
                a aVar = this.f35313b;
                dVar.f(context, textPaint, aVar);
                b bVar = this.f35317f.get();
                if (bVar != null) {
                    textPaint.drawableState = bVar.getState();
                }
                dVar.e(context, textPaint, aVar);
                this.f35316e = true;
            }
            b bVar2 = this.f35317f.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }
}
