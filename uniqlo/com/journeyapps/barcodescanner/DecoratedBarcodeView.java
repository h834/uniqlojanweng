package com.journeyapps.barcodescanner;

import a7.g;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.journeyapps.barcodescanner.BarcodeView;
import com.uniqlo.sg.catalogue.R;
import java.util.List;
import sh.m;
import ui.c;
import ui.h;
import vi.e;

/* loaded from: classes2.dex */
public class DecoratedBarcodeView extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public BarcodeView f10509a;

    /* renamed from: b, reason: collision with root package name */
    public ViewfinderView f10510b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f10511c;

    /* loaded from: classes2.dex */
    public interface a {
    }

    /* loaded from: classes2.dex */
    public class b implements ui.a {

        /* renamed from: a, reason: collision with root package name */
        public final ui.a f10512a;

        public b(ui.a aVar) {
            this.f10512a = aVar;
        }

        @Override // ui.a
        public final void a(List<m> list) {
            for (m mVar : list) {
                ViewfinderView viewfinderView = DecoratedBarcodeView.this.f10510b;
                if (viewfinderView.f10521i.size() < 20) {
                    viewfinderView.f10521i.add(mVar);
                }
            }
            this.f10512a.a(list);
        }

        @Override // ui.a
        public final void b(c cVar) {
            this.f10512a.b(cVar);
        }
    }

    public DecoratedBarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, g.J);
        int resourceId = obtainStyledAttributes.getResourceId(0, R.layout.zxing_barcode_scanner);
        obtainStyledAttributes.recycle();
        View.inflate(getContext(), resourceId, this);
        BarcodeView barcodeView = (BarcodeView) findViewById(R.id.zxing_barcode_surface);
        this.f10509a = barcodeView;
        if (barcodeView != null) {
            barcodeView.b(attributeSet);
            ViewfinderView viewfinderView = (ViewfinderView) findViewById(R.id.zxing_viewfinder_view);
            this.f10510b = viewfinderView;
            if (viewfinderView != null) {
                viewfinderView.setCameraPreview(this.f10509a);
                this.f10511c = (TextView) findViewById(R.id.zxing_status_view);
                return;
            }
            throw new IllegalArgumentException("There is no a com.journeyapps.barcodescanner.ViewfinderView on provided layout with the id \"zxing_viewfinder_view\".");
        }
        throw new IllegalArgumentException("There is no a com.journeyapps.barcodescanner.BarcodeView on provided layout with the id \"zxing_barcode_surface\".");
    }

    public final void a(ui.a aVar) {
        BarcodeView barcodeView = this.f10509a;
        b bVar = new b(aVar);
        barcodeView.getClass();
        barcodeView.I = BarcodeView.b.SINGLE;
        barcodeView.J = bVar;
        barcodeView.i();
    }

    public BarcodeView getBarcodeView() {
        return (BarcodeView) findViewById(R.id.zxing_barcode_surface);
    }

    public e getCameraSettings() {
        return this.f10509a.getCameraSettings();
    }

    public h getDecoderFactory() {
        return this.f10509a.getDecoderFactory();
    }

    public TextView getStatusView() {
        return this.f10511c;
    }

    public ViewfinderView getViewFinder() {
        return this.f10510b;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 != 24) {
            if (i10 != 25) {
                if (i10 == 27 || i10 == 80) {
                    return true;
                }
                return super.onKeyDown(i10, keyEvent);
            }
            this.f10509a.setTorch(false);
            return true;
        }
        this.f10509a.setTorch(true);
        return true;
    }

    public void setCameraSettings(e eVar) {
        this.f10509a.setCameraSettings(eVar);
    }

    public void setDecoderFactory(h hVar) {
        this.f10509a.setDecoderFactory(hVar);
    }

    public void setStatusText(String str) {
        TextView textView = this.f10511c;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setTorchListener(a aVar) {
    }
}
