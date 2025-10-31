package xh;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.Handler;

/* compiled from: AmbientLightManager.java */
/* loaded from: classes2.dex */
public final class b implements SensorEventListener {

    /* renamed from: a, reason: collision with root package name */
    public final vi.d f35729a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f35730b = new Handler();

    public b(Context context, vi.d dVar, vi.e eVar) {
        this.f35729a = dVar;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float f10 = sensorEvent.values[0];
        if (this.f35729a != null) {
            Handler handler = this.f35730b;
            if (f10 <= 45.0f) {
                handler.post(new a(0, this, true));
            } else if (f10 >= 450.0f) {
                handler.post(new a(0, this, false));
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i10) {
    }
}
