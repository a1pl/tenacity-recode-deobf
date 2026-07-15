package a.core.util;

public abstract class C148 {
   public C311 timerUtil = new C311();
   protected int duration;
   protected double endPoint;
   protected C155 direction;

   public C148(int var1, double var2) {
      this(var1, var2, C155.FORWARDS);
   }

   public C148(int var1, double var2, C155 var4) {
      this.duration = var1;
      this.endPoint = var2;
      this.direction = var4;
   }

   public boolean finished(C155 var1) {
      return this.isDone() && this.direction.equals(var1);
   }

   public double getLinearOutput() {
      return 1.0 - (double)this.timerUtil.getTime() / this.duration * this.endPoint;
   }

   public double getEndPoint() {
      return this.endPoint;
   }

   public void setEndPoint(double var1) {
      this.endPoint = var1;
   }

   public void reset() {
      this.timerUtil.reset();
   }

   public boolean isDone() {
      return this.timerUtil.hasTimeElapsed((long)this.duration);
   }

   public void changeDirection() {
      this.setDirection(this.direction.opposite());
   }

   public C155 getDirection() {
      return this.direction;
   }

   public C148 setDirection(C155 var1) {
      if (this.direction != var1) {
         this.direction = var1;
         this.timerUtil.setTime(System.currentTimeMillis() - (this.duration - Math.min((long)this.duration, this.timerUtil.getTime())));
      }

      return this;
   }

   public void setDuration(int var1) {
      this.duration = var1;
   }

   protected boolean correctOutput() {
      return false;
   }

   public Double getOutput() {
      if (this.direction.forwards()) {
         return this.isDone() ? this.endPoint : this.getEquation((double)this.timerUtil.getTime() / this.duration) * this.endPoint;
      } else if (this.isDone()) {
         return 0.0;
      } else if (this.correctOutput()) {
         double var1 = Math.min((long)this.duration, Math.max(0L, this.duration - this.timerUtil.getTime()));
         return this.getEquation(var1 / this.duration) * this.endPoint;
      } else {
         return (1.0 - this.getEquation((double)this.timerUtil.getTime() / this.duration)) * this.endPoint;
      }
   }

   protected abstract double getEquation(double var1);
}
