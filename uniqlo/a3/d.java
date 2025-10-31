package a3;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;

/* compiled from: OrientationListener.java */
/* loaded from: classes.dex */
public final class d implements SensorEventListener {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f176a = new float[16];

    /* renamed from: b, reason: collision with root package name */
    public final float[] f177b = new float[16];

    /* renamed from: c, reason: collision with root package name */
    public final float[] f178c = new float[16];

    /* renamed from: d, reason: collision with root package name */
    public final float[] f179d = new float[3];

    /* renamed from: e, reason: collision with root package name */
    public final Display f180e;

    /* renamed from: f, reason: collision with root package name */
    public final a[] f181f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f182g;

    /* compiled from: OrientationListener.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(float f10, float[] fArr);
    }

    public d(Display display, a... aVarArr) {
        this.f180e = display;
        this.f181f = aVarArr;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        int i10;
        float[] fArr = sensorEvent.values;
        float[] fArr2 = this.f176a;
        SensorManager.getRotationMatrixFromVector(fArr2, fArr);
        int rotation = this.f180e.getRotation();
        float[] fArr3 = this.f177b;
        if (rotation != 0) {
            int i11 = 129;
            if (rotation != 1) {
                i10 = 130;
                if (rotation != 2) {
                    if (rotation == 3) {
                        i11 = 130;
                        i10 = 1;
                    } else {
                        throw new IllegalStateException();
                    }
                }
            } else {
                i10 = 129;
                i11 = 2;
            }
            System.arraycopy(fArr2, 0, fArr3, 0, fArr3.length);
            SensorManager.remapCoordinateSystem(fArr3, i11, i10, fArr2);
        }
        SensorManager.remapCoordinateSystem(fArr2, 1, 131, fArr3);
        float[] fArr4 = this.f179d;
        SensorManager.getOrientation(fArr3, fArr4);
        float f10 = fArr4[2];
        Matrix.rotateM(this.f176a, 0, 90.0f, 1.0f, 0.0f, 0.0f);
        float[] fArr5 = this.f176a;
        if (!this.f182g) {
            c.a(this.f178c, fArr5);
            this.f182g = true;
        }
        System.arraycopy(fArr5, 0, fArr3, 0, fArr3.length);
        Matrix.multiplyMM(fArr5, 0, this.f177b, 0, this.f178c, 0);
        for (a aVar : this.f181f) {
            aVar.a(f10, fArr2);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i10) {
    }
}
