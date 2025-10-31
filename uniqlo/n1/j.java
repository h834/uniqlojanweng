package n1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.annotation.NonNull;

/* compiled from: TypefaceEmojiSpan.java */
/* loaded from: classes.dex */
public final class j extends f {
    public j(@NonNull e eVar) {
        super(eVar);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(@NonNull Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, @NonNull Paint paint) {
        androidx.emoji2.text.d.a().getClass();
        e eVar = this.f23829b;
        androidx.emoji2.text.h hVar = eVar.f23826b;
        Typeface typeface = hVar.f3289d;
        Typeface typeface2 = paint.getTypeface();
        paint.setTypeface(typeface);
        canvas.drawText(hVar.f3287b, eVar.f23825a * 2, 2, f10, i13, paint);
        paint.setTypeface(typeface2);
    }
}
