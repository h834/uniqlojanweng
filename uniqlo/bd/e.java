package bd;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.annotation.NonNull;

/* compiled from: TextAppearance.java */
/* loaded from: classes2.dex */
public final class e extends androidx.datastore.preferences.protobuf.f {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f6722b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TextPaint f6723c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.datastore.preferences.protobuf.f f6724d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f6725e;

    public e(d dVar, Context context, TextPaint textPaint, androidx.datastore.preferences.protobuf.f fVar) {
        this.f6725e = dVar;
        this.f6722b = context;
        this.f6723c = textPaint;
        this.f6724d = fVar;
    }

    @Override // androidx.datastore.preferences.protobuf.f
    public final void k(int i10) {
        this.f6724d.k(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.f
    public final void o(@NonNull Typeface typeface, boolean z10) {
        this.f6725e.g(this.f6722b, this.f6723c, typeface);
        this.f6724d.o(typeface, z10);
    }
}
