package androidx.appcompat.app;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.AlertController;

/* compiled from: AlertController.java */
/* loaded from: classes.dex */
public final class a implements AdapterView.OnItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AlertController f2131a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AlertController.b f2132b;

    public a(AlertController.b bVar, AlertController alertController) {
        this.f2132b = bVar;
        this.f2131a = alertController;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        AlertController.b bVar = this.f2132b;
        DialogInterface.OnClickListener onClickListener = bVar.f2125q;
        AlertController alertController = this.f2131a;
        onClickListener.onClick(alertController.f2084b, i10);
        if (!bVar.f2127s) {
            alertController.f2084b.dismiss();
        }
    }
}
