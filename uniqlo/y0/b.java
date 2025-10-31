package y0;

import android.content.ClipData;
import android.content.ClipDescription;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import v0.c;
import v0.e0;
import y0.d;

/* compiled from: InputConnectionCompat.java */
/* loaded from: classes.dex */
public final class b extends InputConnectionWrapper {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f36449a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(InputConnection inputConnection, a1.c cVar) {
        super(inputConnection, false);
        this.f36449a = cVar;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
        d dVar;
        Bundle bundle2;
        c.b c0463c;
        if (inputContentInfo == null) {
            dVar = null;
        } else {
            dVar = new d(new d.a(inputContentInfo));
        }
        View view = (View) ((a1.c) this.f36449a).f125b;
        boolean z10 = false;
        if ((i10 & 1) != 0) {
            try {
                ((d.a) dVar.f36450a).b();
                InputContentInfo inputContentInfo2 = (InputContentInfo) ((d.a) dVar.f36450a).a();
                if (bundle == null) {
                    bundle2 = new Bundle();
                } else {
                    bundle2 = new Bundle(bundle);
                }
                bundle2.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfo2);
            } catch (Exception e10) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e10);
            }
        } else {
            bundle2 = bundle;
        }
        ClipDescription description = ((d.a) dVar.f36450a).f36451a.getDescription();
        d.a aVar = (d.a) dVar.f36450a;
        ClipData clipData = new ClipData(description, new ClipData.Item(aVar.f36451a.getContentUri()));
        if (Build.VERSION.SDK_INT >= 31) {
            c0463c = new c.a(clipData, 2);
        } else {
            c0463c = new c.C0463c(clipData, 2);
        }
        c0463c.a(aVar.f36451a.getLinkUri());
        c0463c.setExtras(bundle2);
        if (e0.i(view, c0463c.build()) == null) {
            z10 = true;
        }
        if (z10) {
            return true;
        }
        return super.commitContent(inputContentInfo, i10, bundle);
    }
}
