# Deployment Guide for BFHL API

This guide explains how to deploy the BFHL API to Railway or Render.

## Pre-deployment Checklist

- [ ] All tests passing locally: `mvn test`
- [ ] Build successful: `mvn clean package`
- [ ] `system.properties` file exists with Java 17
- [ ] `Procfile` exists
- [ ] `.gitignore` configured
- [ ] Code committed to GitHub

## Option 1: Deploy to Railway (Easiest)

Railway is the recommended option - very simple setup.

### Step 1: Prepare GitHub Repository

1. Push your code to GitHub
2. Ensure the following files are in the root:
   - `pom.xml`
   - `system.properties` (with `java.runtime.version=17`)
   - `Procfile`

### Step 2: Create Railway Account

1. Go to [railway.app](https://railway.app)
2. Click "Start Project"
3. Sign in with GitHub
4. Authorize Railway to access your repositories

### Step 3: Deploy Project

1. Click "New Project"
2. Select "Deploy from GitHub repo"
3. Search for your repository
4. Select your `bajaj` repository
5. Railway will automatically:
   - Detect Maven project
   - Install dependencies
   - Build with `mvn clean package`
   - Deploy the JAR

### Step 4: Configure Environment Variables

1. In Railway dashboard, go to your project
2. Click "Variables" tab
3. Add the following environment variables:
   ```
   SPRING_APPLICATION_NAME=bfhl-api
   BFHL_USER_FULL_NAME=john_doe
   BFHL_USER_DOB=17091999
   BFHL_USER_EMAIL=john@xyz.com
   BFHL_USER_ROLL_NUMBER=ABCD123
   ```

### Step 5: Get Your API URL

1. In Railway dashboard, click on your service
2. Click "Deployments"
3. Copy the public URL (e.g., `https://railway-project-xxxxx.railway.app`)
4. Your API endpoint: `https://railway-project-xxxxx.railway.app/bfhl`

### Step 6: Test Your API

```bash
curl -X POST https://railway-project-xxxxx.railway.app/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["a", "1", "334", "4", "R", "$"]}'
```

## Option 2: Deploy to Render

### Step 1: Prepare GitHub Repository

Same as Railway - push code to GitHub with `pom.xml`, `system.properties`, and `Procfile`.

### Step 2: Create Render Account

1. Go to [render.com](https://render.com)
2. Click "Sign up"
3. Sign up with GitHub

### Step 3: Create Web Service

1. In Render dashboard, click "New +"
2. Select "Web Service"
3. Select "Connect a repository"
4. Search for your `bajaj` repository
5. Click "Connect"

### Step 4: Configure Deployment Settings

1. **Name**: `bfhl-api`
2. **Environment**: `Java`
3. **Build Command**: 
   ```
   mvn clean package
   ```
4. **Start Command**: 
   ```
   java -jar target/bfhl-api-1.0.0.jar
   ```
5. **Instance Type**: Select appropriate tier (Free or Paid)

### Step 5: Add Environment Variables

1. Scroll down to "Environment"
2. Add the following variables:
   ```
   SPRING_APPLICATION_NAME=bfhl-api
   BFHL_USER_FULL_NAME=john_doe
   BFHL_USER_DOB=17091999
   BFHL_USER_EMAIL=john@xyz.com
   BFHL_USER_ROLL_NUMBER=ABCD123
   ```

### Step 6: Deploy

1. Click "Create Web Service"
2. Render will start building and deploying
3. Wait for "Live" status (usually 2-3 minutes)

### Step 7: Get Your API URL

1. In Render dashboard, click on your service
2. Copy the service URL (e.g., `https://bfhl-api-xxxxx.onrender.com`)
3. Your API endpoint: `https://bfhl-api-xxxxx.onrender.com/bfhl`

### Step 8: Test Your API

```bash
curl -X POST https://bfhl-api-xxxxx.onrender.com/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["a", "1", "334", "4", "R", "$"]}'
```

## Troubleshooting

### Build Fails

**Issue**: `java.lang.UnsupportedClassVersionError`

**Solution**: Ensure `system.properties` contains:
```
java.runtime.version=17
```

### Port Issues

**Issue**: Application doesn't start on Railway/Render

**Solution**: Ensure `application.properties` has:
```
server.port=8080
```
Railway/Render will override this with their own port via environment variable.

### Configuration Not Applied

**Issue**: Environment variables not working

**Solution**:
1. Restart the deployment after adding variables
2. Check deployment logs for errors
3. Ensure variable names match exactly

### Test API Returns 404

**Issue**: Endpoint not found

**Solution**: 
1. Check deployment logs for errors
2. Ensure API started successfully
3. Wait 1-2 minutes for full startup
4. Try `/bfhl/health` endpoint first

## Monitoring

### Railway
1. Go to project dashboard
2. Click "Logs" to view real-time logs
3. Click "Metrics" to view CPU/Memory usage

### Render
1. Go to service dashboard
2. Click "Logs" to view real-time logs
3. Uptime monitor shows status

## Re-deployment

### After Code Changes

Both Railway and Render support automatic deployment:

1. Make changes locally
2. Commit and push to GitHub
3. Railway/Render automatically detects changes
4. Builds and deploys within minutes

### Manual Redeploy

**Railway**:
1. Go to "Deployments"
2. Click "Deploy" button on latest deployment

**Render**:
1. Go to "Manual Deploy"
2. Click "Deploy latest commit"

## Performance Tips

1. **Railway**: Recommended for free deployments (supports Java well)
2. **Render**: Free tier goes to sleep after 15 min of inactivity, wake-up takes 5-10 seconds
3. **Both**: Monitor startup time in logs

## Cost Estimation

- **Railway**: Free tier with $5 credit/month
- **Render**: Free tier with auto-sleep
- **Both**: Paid tiers available for production use

## Next Steps

1. Deploy to your chosen platform
2. Test with provided examples
3. Submit the final URL in the form
4. URL format: `https://your-domain.com/bfhl`

## Support

- Railway docs: https://docs.railway.app/
- Render docs: https://render.com/docs/
- Spring Boot deployment: https://spring.io/guides/
