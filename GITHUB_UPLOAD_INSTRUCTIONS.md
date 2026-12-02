# Uploading CBMS to GitHub

1. Sign in to GitHub and create a new empty repository (for example, `CBMS-Complaint-Booking-Management-System`). Do **not** check "Add a README" or ".gitignore".
2. Copy the repository URL (for example, `https://github.com/<your-username>/CBMS-Complaint-Booking-Management-System.git`).
3. Open Command Prompt inside this `GitHub_Repository` folder and run:
   ```bat
   git init
   git add .
   git commit -m "Initial commit: Complaint Booking Management System (CBMS)"
   git branch -M main
   git remote add origin <YOUR_GITHUB_REPO_URL>
   git push -u origin main
   ```
4. Paste your live GitHub repository URL into `CBMS.txt` in the root of `CBMS_Final_Submission`.
